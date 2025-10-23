package main.ui.zivotinje;

import main.data.zivotinja.Zivotinja;
import main.ui.EntryPoints;
import main.ui.components.deletebutton.DeleteButtonEditor;
import main.ui.components.deletebutton.DeleteButtonRenderer;
import main.ui.components.kavezcombo.KavezComboBox;
import main.ui.components.polcombo.PolComboBox;
import main.ui.components.vrstacombo.VrstaComboBox;

import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableRowSorter;
import javax.swing.text.DateFormatter;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ZivotinjeUI extends JFrame {

    public ZivotinjeUI() throws HeadlessException {
        super(EntryPoints.ZIVOTINJE.getLabel());

        prepareGUI();
    }

    private void prepareGUI() {
        setLayout(new BorderLayout());

        // Top panel with title and button
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Pregled životinja");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));
        JButton newEntryButton = new JButton("Dodaj novu životinju");
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(newEntryButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table setup
        ZivotinjeTableModel tableModel = new ZivotinjeTableModel();
        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();
        tableModel.getTableColumns().forEach(columnModel::addColumn);

        JTable table = new JTable(tableModel, columnModel);

        // Set up custom cell editors (including pol and vrsta dropdowns)
        tableModel.setupTableColumns(table);

        int lastIndex = tableModel.getColumnCount() - 1;
        table.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        table.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(table));

        TableRowSorter<ZivotinjeTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        newEntryButton.addActionListener(e -> {
            JTextField imeField = new JTextField();
            JTextField godinaRodjenjaField = new JTextField();
            JTextField godinaDolaskaField = new JTextField();

            PolComboBox polField = new PolComboBox(); // Use PolComboBox for gender
            JTextField masZivField = new JTextField();
            JTextField brKartField = new JTextField();

            JFormattedTextField datVakField = new JFormattedTextField(
                    new DateFormatter(new SimpleDateFormat("dd.MM.yyyy"))
            );
            datVakField.setValue(new Date());

            VrstaComboBox vrstaField = new VrstaComboBox(); // Use VrstaComboBox for species
            KavezComboBox kavezField = new KavezComboBox(); // Use KavezComboBox for cage

            JPanel panel = new JPanel(new GridLayout(0, 2));
            panel.add(new JLabel("Ime:"));
            panel.add(imeField);
            panel.add(new JLabel("Godina rodjenja:"));
            panel.add(godinaRodjenjaField);
            panel.add(new JLabel("Godina dolaska:"));
            panel.add(godinaDolaskaField);
            panel.add(new JLabel("Broj kaveza:"));
            panel.add(kavezField);
            panel.add(new JLabel("Pol:"));
            panel.add(polField);
            panel.add(new JLabel("Mas Ziv:"));
            panel.add(masZivField);
            panel.add(new JLabel("Br Kart:"));
            panel.add(brKartField);
            panel.add(new JLabel("Dat Vak:"));
            panel.add(datVakField);
            panel.add(new JLabel("Vrsta:"));
            panel.add(vrstaField);

            int result = JOptionPane.showConfirmDialog(
                    this, panel, "Dodaj novu životinju", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );
            if (result == JOptionPane.OK_OPTION) {
                // Parse and validate input, then add to service/model
                String ime = imeField.getText();
                Integer godinaRodjenja = Integer.parseInt(godinaRodjenjaField.getText());
                Integer godinaDolaska = Integer.parseInt(godinaDolaskaField.getText());
                Integer kavez = kavezField.getSelectedBrKav(); // Get selected cage ID from combo box
                String pol = polField.getSelectedPol(); // Get selected gender from combo box
                Float masZiv = Float.parseFloat(masZivField.getText());
                Long brKart = Long.parseLong(brKartField.getText());
                Date datVak = (Date) datVakField.getValue();
                Long vrsta = vrstaField.getSelectedIdVrste(); // Get selected species ID from combo box

                Zivotinja nova = new Zivotinja(ime, godinaRodjenja, godinaDolaska, pol, masZiv, brKart, datVak, vrsta, kavez);

                tableModel.addRow(nova);
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
}
