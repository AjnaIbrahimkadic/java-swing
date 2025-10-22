package main.ui.zivotinje;

import main.data.zivotinja.Zivotinja;
import main.data.zivotinja.ZivotinjaService;
import main.ui.EntryPoints;
import main.ui.components.DeleteButtonEditor;
import main.ui.components.DeleteButtonRenderer;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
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
        int lastIndex = tableModel.getColumnCount() - 1;
        table.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        table.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(table));

        TableRowSorter<ZivotinjeTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        newEntryButton.addActionListener(e -> {
            JTextField imeField = new JTextField();
            JTextField godinaRodjenjaField = new JTextField();
            JTextField godinaDolaskaField = new JTextField();

            JTextField polField = new JTextField();
            JTextField masZivField = new JTextField();
            JTextField brKartField = new JTextField();

            JFormattedTextField datVakField = new JFormattedTextField(
                    new DateFormatter(new SimpleDateFormat("dd.MM.yyyy"))
            );
            datVakField.setValue(new Date());

            JTextField vrstaField = new JTextField();
            JTextField kavezField = new JTextField();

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
                Long kavez = Long.parseLong(kavezField.getText());
                String pol = polField.getText();
                Float masZiv = Float.parseFloat(masZivField.getText());
                Long brKart = Long.parseLong(brKartField.getText());
                Date datVak = (Date) datVakField.getValue();
                Long vrsta = Long.parseLong(vrstaField.getText());

                Zivotinja nova = new Zivotinja(
                        ime, godinaRodjenja, godinaDolaska, pol, masZiv,
                        brKart, datVak, vrsta, kavez
                );

                ZivotinjaService.getInstance().create(nova);
                ((AbstractTableModel) table.getModel()).fireTableDataChanged();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
}
