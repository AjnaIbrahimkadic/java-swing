package main.ui.zivotinje;

import main.data.zivotinja.Zivotinja;
import main.data.zivotinja.ZivotinjaService;
import main.ui.EntryPoints;
import main.ui.components.deletebutton.DeleteButtonEditor;
import main.ui.components.deletebutton.DeleteButtonRenderer;
import main.ui.components.kavezcombo.KavezComboBox;
import main.ui.components.polcombo.PolComboBox;
import main.ui.components.search.SearchPanel;
import main.ui.components.vrstacombo.VrstaComboBox;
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
 * Glavna UI klasa za upravljanje životinjama u sistemu. Omogucava pregled, dodavanje i brisanje životinja.
 * UI sadrzi tabelu sa svim životinjama, dugme za dodavanje novih životinja i statistiku o ukupnom broju životinja.
 */
public class ZivotinjeUI extends JFrame {

    public ZivotinjeUI() throws HeadlessException {
        super("🦁 " + EntryPoints.ZIVOTINJE.getLabel());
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
        headerPanel.setBackground(UITheme.PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.LARGE_PADDING, UITheme.PADDING, UITheme.LARGE_PADDING));

        // Title with icon
        JLabel titleLabel = new JLabel("🦁 Upravljanje životinjama", SwingConstants.LEFT);
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);

        // Add new button
        JButton newEntryButton = UITheme.createSuccessButton("➕ Dodaj novu životinju");
        newEntryButton.setFont(UITheme.SUBTITLE_FONT);

        // Stats panel
        JPanel statsPanel = createStatsPanel();

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.add(titleLabel, BorderLayout.WEST);
        topRow.add(newEntryButton, BorderLayout.EAST);

        headerPanel.add(topRow, BorderLayout.NORTH);
        headerPanel.add(statsPanel, BorderLayout.SOUTH);

        // Setup button action
        setupNewEntryButton(newEntryButton);

        return headerPanel;
    }

    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statsPanel.setOpaque(false);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.SMALL_PADDING, 0, 0, 0));

        JLabel statsLabel = new JLabel("Sveukupno životinja u sistemu: " + ZivotinjaService.getInstance().countZivotinja());
        statsLabel.setFont(UITheme.SMALL_FONT);
        statsLabel.setForeground(Color.WHITE.darker());

        statsPanel.add(statsLabel);
        return statsPanel;
    }

    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UITheme.BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        // Create table card
        JPanel tableCard = UITheme.createCard();
        tableCard.setLayout(new BorderLayout());

        // Table setup
        ZivotinjeTableModel tableModel = new ZivotinjeTableModel();
        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();
        tableModel.getTableColumns().forEach(columnModel::addColumn);

        JTable table = new JTable(tableModel, columnModel);
        styleTable(table);

        // Set up custom cell editors
        tableModel.setupTableColumns(table);

        int lastIndex = tableModel.getColumnCount() - 1;
        table.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        table.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(table));

        TableRowSorter<ZivotinjeTableModel> sorter = new TableRowSorter<>(tableModel);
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
        table.setSelectionBackground(UITheme.PRIMARY_COLOR.brighter());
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
            JDialog dialog = createAddAnimalDialog();
            dialog.setVisible(true);
        });
    }

    private JDialog createAddAnimalDialog() {
        JDialog dialog = new JDialog(this, "➕ Dodaj novu životinju", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.SUCCESS_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        JLabel titleLabel = new JLabel("➕ Nova životinja", SwingConstants.CENTER);
        titleLabel.setFont(UITheme.SUBTITLE_FONT);
        titleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // Form panel
        JPanel formPanel = createAnimalForm(dialog);

        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(formPanel, BorderLayout.CENTER);

        return dialog;
    }

    private JPanel createAnimalForm(JDialog dialog) {
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(UITheme.BACKGROUND_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        // Create form fields
        JTextField imeField = new JTextField();
        JTextField godinaRodjenjaField = new JTextField();
        JTextField godinaDolaskaField = new JTextField();
        PolComboBox polField = new PolComboBox();
        JTextField masZivField = new JTextField();
        JTextField brKartField = new JTextField();
        JFormattedTextField datVakField = new JFormattedTextField(new DateFormatter(new SimpleDateFormat("dd.MM.yyyy")));
        datVakField.setValue(new Date());
        VrstaComboBox vrstaField = new VrstaComboBox();
        KavezComboBox kavezField = new KavezComboBox();

        // Style fields
        Component[] fields = {imeField, godinaRodjenjaField, godinaDolaskaField, polField, masZivField, brKartField, datVakField, vrstaField, kavezField};
        for (Component field : fields) {
            if (field instanceof JTextField) {
                JTextField textField = (JTextField) field;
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

        String[] labels = {"Ime:", "Godina rođenja:", "Godina dolaska:", "Pol:", "Masa (kg):", "Broj kartona:", "Datum vakcinacije:", "Vrsta:", "Kavez:"};
        Component[] components = {imeField, godinaRodjenjaField, godinaDolaskaField, polField, masZivField, brKartField, datVakField, vrstaField, kavezField};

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
                // ...existing form processing logic...
                String ime = imeField.getText();
                Integer godinaRodjenja = Integer.parseInt(godinaRodjenjaField.getText());
                Integer godinaDolaska = Integer.parseInt(godinaDolaskaField.getText());
                Integer kavez = kavezField.getSelectedBrKav();
                String pol = polField.getSelectedPol();
                Float masZiv = Float.parseFloat(masZivField.getText());
                Long brKart = Long.parseLong(brKartField.getText());
                Date datVak = (Date) datVakField.getValue();
                Long vrsta = vrstaField.getSelectedIdVrste();

                Zivotinja nova = new Zivotinja(ime, godinaRodjenja, godinaDolaska, pol, masZiv, brKart, datVak, vrsta, kavez);

                // Get table model and add row
                ZivotinjeTableModel tableModel = (ZivotinjeTableModel) ((JTable) ((JScrollPane) ((JPanel) ((JPanel) getContentPane().getComponent(1)).getComponent(0)).getComponent(0)).getViewport().getView()).getModel();
                tableModel.addRow(nova);

                dialog.dispose();

                // Show success message
                JOptionPane.showMessageDialog(this, "✅ Životinja je uspešno dodana!", "Uspjeh", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "❌ Greška pri dodavanju životinje: " + ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonsPanel.add(cancelButton);
        buttonsPanel.add(saveButton);

        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        formPanel.add(buttonsPanel, BorderLayout.SOUTH);

        return formPanel;
    }
}
