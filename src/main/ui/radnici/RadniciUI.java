package main.ui.radnici;

import main.data.radnik.Radnik;
import main.ui.EntryPoints;
import main.ui.components.deletebutton.DeleteButtonEditor;
import main.ui.components.deletebutton.DeleteButtonRenderer;
import main.ui.components.radmjestocombo.RadMjestoComboBox;
import main.ui.components.search.SearchPanel;
import main.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import javax.swing.text.DateFormatter;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Glavna UI klasa za upravljanje radnicima. Omogucava pregled, dodavanje i brisanje radnika.
 * UI sadrzi tabelu sa svim radnicima i dugme za dodavanje novog radnika.
 */
public class RadniciUI extends JFrame {

    public RadniciUI() throws HeadlessException {
        super("👨‍💼 " + EntryPoints.RADNICI.getLabel());
        UITheme.setupLookAndFeel();
        prepareGUI();
    }

    private void prepareGUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BACKGROUND_COLOR);
        setLayout(new BorderLayout());

        // Create header panel
        JPanel headerPanel = createHeaderPanel();

        // Create main content panel
        JPanel contentPanel = createContentPanel();

        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.SECONDARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.LARGE_PADDING, UITheme.PADDING, UITheme.LARGE_PADDING));

        // Title with icon
        JLabel titleLabel = new JLabel("👨‍💼 Upravljanje radnicima", SwingConstants.LEFT);
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);

        // Add new button
        JButton newEntryButton = UITheme.createSuccessButton("➕ Dodaj novog radnika");
        newEntryButton.setFont(UITheme.SUBTITLE_FONT);

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.add(titleLabel, BorderLayout.WEST);
        topRow.add(newEntryButton, BorderLayout.EAST);

        headerPanel.add(topRow, BorderLayout.CENTER);

        // Setup button action
        setupNewEntryButton(newEntryButton);

        return headerPanel;
    }

    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UITheme.BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        // Create table card
        JPanel tableCard = UITheme.createCard();
        tableCard.setLayout(new BorderLayout());

        // Table setup
        RadniciTableModel tableModel = new RadniciTableModel();
        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();
        tableModel.getTableColumns().forEach(columnModel::addColumn);

        JTable table = new JTable(tableModel, columnModel);
        styleTable(table);

        int lastIndex = tableModel.getColumnCount() - 1;
        table.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        table.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(table));

        TableRowSorter<RadniciTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        // Add search panel
        SearchPanel searchPanel = new SearchPanel(table, sorter);
        tableCard.add(searchPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        tableCard.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(tableCard, BorderLayout.CENTER);

        return contentPanel;
    }

    private void styleTable(JTable table) {
        table.setFont(UITheme.BODY_FONT);
        table.setRowHeight(40);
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

    private void setupNewEntryButton(JButton newEntryButton) {
        newEntryButton.addActionListener(e -> {
            JDialog dialog = createAddEmployeeDialog();
            dialog.setVisible(true);
        });
    }

    private JDialog createAddEmployeeDialog() {
        JDialog dialog = new JDialog(this, "👨‍💼 Dodaj novog radnika", true);
        dialog.setSize(500, 550);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.SUCCESS_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        JLabel titleLabel = new JLabel("👨‍💼 Novi radnik", SwingConstants.CENTER);
        titleLabel.setFont(UITheme.SUBTITLE_FONT);
        titleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // Form panel
        JPanel formPanel = createEmployeeForm(dialog);

        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(formPanel, BorderLayout.CENTER);

        return dialog;
    }

    private JPanel createEmployeeForm(JDialog dialog) {
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(UITheme.BACKGROUND_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        // Create form fields
        JTextField mbrUpField = new JTextField();
        JTextField jbmgField = new JTextField();
        JTextField imeUpField = new JTextField();
        JTextField prezUpField = new JTextField();
        JFormattedTextField datRodField = new JFormattedTextField(new DateFormatter(new SimpleDateFormat("dd.MM.yyyy")));
        datRodField.setValue(new Date());
        JTextField godZapField = new JTextField();
        JTextField zvanjeField = new JTextField();
        JTextField postBrField = new JTextField();
        RadMjestoComboBox sifRadMjField = new RadMjestoComboBox();

        // Style fields
        Component[] fields = {mbrUpField, jbmgField, imeUpField, prezUpField, datRodField, godZapField, zvanjeField, postBrField, sifRadMjField};
        for (Component field : fields) {
            if (field instanceof JTextField textField) {
                textField.setFont(UITheme.BODY_FONT);
                textField.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1),
                        BorderFactory.createEmptyBorder(UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING)
                ));
            }
        }

        // Create form layout
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBackground(UITheme.BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING);
        gbc.anchor = GridBagConstraints.WEST;

        String[] labels = {"JMBG:", "Ime:", "Prezime:", "Datum rođenja:", "Godina zaposlenja:", "Zvanje:", "Poštanski broj:", "Šifra radnog mesta:"};
        Component[] components = {jbmgField, imeUpField, prezUpField, datRodField, godZapField, zvanjeField, postBrField, sifRadMjField};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.fill = GridBagConstraints.NONE;
            gbc.weightx = 0;

            JLabel label = new JLabel(labels[i]);
            label.setFont(UITheme.BODY_FONT);
            label.setForeground(UITheme.TEXT_COLOR);
            fieldsPanel.add(label, gbc);

            gbc.gridx = 1;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1;
            fieldsPanel.add(components[i], gbc);
        }

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonsPanel.setBackground(UITheme.BACKGROUND_COLOR);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, 0, 0, 0));

        JButton cancelButton = UITheme.createDangerButton("❌ Otkaži");
        JButton saveButton = UITheme.createSuccessButton("✅ Sačuvaj");

        cancelButton.addActionListener(e -> dialog.dispose());

        saveButton.addActionListener(e -> {
            try {
                // DONE: izbrisat mbr jer je primary, poslati ostale u konstruktoru

                Long jbmg = Long.parseLong(jbmgField.getText());
                String imeUp = imeUpField.getText();
                String prezUp = prezUpField.getText();
                Date datRod = (Date) datRodField.getValue();
                Integer godZap = Integer.parseInt(godZapField.getText());
                String zvanje = zvanjeField.getText();
                Long postBr = Long.parseLong(postBrField.getText());
                Integer sifRadMj = sifRadMjField.getSelectedSifRadMj();
                Radnik novi = new Radnik(jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj);

                // Get table model and add row
                RadniciTableModel tableModel = (RadniciTableModel) ((JTable) ((JScrollPane) ((JPanel) ((JPanel) getContentPane().getComponent(1)).getComponent(0)).getComponent(0)).getViewport().getView()).getModel();
                tableModel.addRow(novi);

                dialog.dispose();

                // Show success message
                JOptionPane.showMessageDialog(this, "✅ Radnik je uspješno dodan!", "Uspjeh", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Greška pri dodavanju radnika: " + ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonsPanel.add(cancelButton);
        buttonsPanel.add(saveButton);

        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        formPanel.add(buttonsPanel, BorderLayout.SOUTH);

        return formPanel;
    }
}
