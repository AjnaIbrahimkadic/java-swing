package main.ui.raspored;

import main.data.radnik.Radnik;
import main.data.radnik.RadnikService;
import main.data.raspored.RasporedService;
import main.data.raspored.ZivotinjaVrstaDetalji;
import main.data.vrsta.Vrsta;
import main.ui.EntryPoints;
import main.ui.components.deletebutton.DeleteButtonEditor;
import main.ui.components.deletebutton.DeleteButtonRenderer;
import main.ui.components.search.SearchPanel;
import main.ui.components.vrstacombo.VrstaComboBox;
import main.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class RasporedUI extends JFrame {
    private JTable rasporedTable;
    private RasporedTableModel tableModel;
    private JComboBox<RadnikComboItem> radnikCombo;
    private VrstaComboBox vrstaCombo;
    private JTextArea informationPanel;

    public RasporedUI() {
        super("📅 " + EntryPoints.RASPORED.getLabel());
        UITheme.setupLookAndFeel();
        prepareGUI();
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
    }

    private void prepareGUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(UITheme.BACKGROUND_COLOR);

        // Header panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBackground(UITheme.BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        // Control panel with combo boxes and add button
        JPanel controlPanel = createControlPanel();
        contentPanel.add(controlPanel, BorderLayout.NORTH);

        // Table panel
        JPanel tablePanel = createTablePanel();
        contentPanel.add(tablePanel, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.SECONDARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.LARGE_PADDING, UITheme.PADDING, UITheme.LARGE_PADDING));

        JLabel titleLabel = new JLabel("📅 Upravljanje rasporedima", SwingConstants.LEFT);
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel, BorderLayout.WEST);

        return headerPanel;
    }

    private JPanel createControlPanel() {
        JPanel controlPanel = new JPanel(new BorderLayout(10, 10));
        controlPanel.setBackground(UITheme.BACKGROUND_COLOR);
        controlPanel.setBorder(BorderFactory.createTitledBorder("Dodaj novu raspodjelu"));

        // Left panel for controls
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        leftPanel.setOpaque(false);

        // Radnik combo
        radnikCombo = new JComboBox<>();
        radnikCombo.setPreferredSize(new Dimension(200, 30));
        populateRadnikCombo();

        // Vrsta combo
        vrstaCombo = new VrstaComboBox();
        vrstaCombo.setPreferredSize(new Dimension(200, 30));

        // Add button
        JButton addButton = UITheme.createSuccessButton("➕ Dodaj");
        addButton.setPreferredSize(new Dimension(120, 30));
        addButton.addActionListener(e -> handleAddAssignment());

        leftPanel.add(new JLabel("Radnik:"));
        leftPanel.add(radnikCombo);
        leftPanel.add(new JLabel("Vrsta:"));
        leftPanel.add(vrstaCombo);
        leftPanel.add(addButton);

        controlPanel.add(leftPanel, BorderLayout.CENTER);

        // Information panel
        informationPanel = new JTextArea(5, 40);
        informationPanel.setEditable(false);
        informationPanel.setLineWrap(true);
        informationPanel.setWrapStyleWord(true);
        informationPanel.setOpaque(false);
        informationPanel.setBorder(BorderFactory.createEmptyBorder());
        informationPanel.setText("Pritisnite na red u tabeli da vidite detalje o zivotinjama.");

        controlPanel.add(new JScrollPane(informationPanel), BorderLayout.SOUTH);

        return controlPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = UITheme.createCard();
        tablePanel.setLayout(new BorderLayout());

        // Create table
        tableModel = new RasporedTableModel();
        rasporedTable = new JTable(tableModel);
        styleTable(rasporedTable);

        // Add delete button renderer and editor
        int lastIndex = tableModel.getColumnCount() - 1;
        rasporedTable.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        rasporedTable.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(rasporedTable));

        // Add row sorter
        TableRowSorter<RasporedTableModel> sorter = new TableRowSorter<>(tableModel);
        rasporedTable.setRowSorter(sorter);

        // Add search panel
        SearchPanel searchPanel = new SearchPanel(rasporedTable, sorter);
        tablePanel.add(searchPanel, BorderLayout.NORTH);

        // Add row selection listener
        rasporedTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && rasporedTable.getSelectedRow() != -1) {
                handleRowSelection();
            }
        });

        JScrollPane scrollPane = new JScrollPane(rasporedTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private void styleTable(JTable table) {
        table.setFont(UITheme.BODY_FONT);
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setGridColor(UITheme.BORDER_COLOR);
        table.setSelectionBackground(UITheme.SECONDARY_COLOR.brighter());
        table.setSelectionForeground(Color.WHITE);
        table.setBackground(Color.WHITE);
        table.setIntercellSpacing(new Dimension(1, 1));

        // Style header
        JTableHeader header = table.getTableHeader();
        header.setFont(UITheme.SUBTITLE_FONT);
        header.setBackground(UITheme.SECONDARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(UITheme.SMALL_PADDING, 0, UITheme.SMALL_PADDING, 0));
        header.setReorderingAllowed(false);
    }

    private void populateRadnikCombo() {
        radnikCombo.removeAllItems();
        for (Radnik r : RadnikService.getInstance().getAll()) {
            radnikCombo.addItem(new RadnikComboItem(r.getMbrUp(), r.getImeUp() + " " + r.getPrezUp()));
        }
    }

    private void handleAddAssignment() {
        if (radnikCombo.getSelectedItem() == null || vrstaCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Molimo odaberite radnika i vrstu!", "Upozorenje", JOptionPane.WARNING_MESSAGE);
            return;
        }

        RadnikComboItem radnik = (RadnikComboItem) radnikCombo.getSelectedItem();
        Vrsta vrsta = (Vrsta) vrstaCombo.getSelectedItem();

        RasporedService.getInstance().createAssignment(radnik.getId(), vrsta.getIdVrste());

        JOptionPane.showMessageDialog(this,
                "Dodana raspodjela:\nRadnik: " + radnik.getLabel() + "\nVrsta: " + vrsta.getNazivVrste(),
                "Uspješno", JOptionPane.INFORMATION_MESSAGE);

        tableModel.refreshData();
    }

    private void handleDeleteAssignment(int row) {
        if (row < 0 || row >= tableModel.getRowCount()) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Da li ste sigurni da želite obrisati ovu raspodjelu?",
                "Potvrda brisanja", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            JOptionPane.showMessageDialog(this, "Raspodjela obrisana!", "Uspješno", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleRowSelection() {
        int selectedRow = rasporedTable.getSelectedRow();
        if (selectedRow == -1) return;

        // Get the actual row from the sorter
        int modelRow = rasporedTable.convertRowIndexToModel(selectedRow);

        // Get the assignment data
        var assignment = tableModel.getAssignmentAt(modelRow);

        // Get zivotinje in this enclosure
        List<ZivotinjaVrstaDetalji> zivotinje = RasporedService.getInstance().getAnimalsDetails(assignment.getVrstaId());

        // Display information
        StringBuilder info = new StringBuilder();
        info.append("Radnik: ").append(assignment.getImeUp()).append(" ").append(assignment.getPrezUp()).append("\n");
        info.append("Detalji o životinjama:\n");
        if (zivotinje.isEmpty()) {
            info.append("  Nema životinja");
        } else {
            for (ZivotinjaVrstaDetalji animal : zivotinje) {
                info.append("  • ").append(animal).append("\n");
            }
        }

        informationPanel.setText(info.toString());
    }

    // Helper class for radnik combo
    private static class RadnikComboItem {
        private Long id;
        private String label;

        RadnikComboItem(Long id, String label) {
            this.id = id;
            this.label = label;
        }

        public Long getId() {
            return id;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public String toString() {
            return label;
        }
    }
}
