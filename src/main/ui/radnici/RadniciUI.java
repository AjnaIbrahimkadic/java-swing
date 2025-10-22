package main.ui.radnici;

import main.data.radnik.Radnik;
import main.data.radnik.RadnikService;
import main.ui.EntryPoints;
import main.ui.components.DeleteButtonEditor;
import main.ui.components.DeleteButtonRenderer;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class RadniciUI extends JFrame {

    public RadniciUI() throws HeadlessException {
        super(EntryPoints.RADNICI.getLabel());

        prepareGUI();
    }

    private void prepareGUI() {
        setLayout(new BorderLayout());

        // Top panel with title and button
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Pregled radnika");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));
        JButton newEntryButton = new JButton("Dodaj novog radnika");
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(newEntryButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table setup
        RadniciTableModel tableModel = new RadniciTableModel();
        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();
        tableModel.getTableColumns().forEach(columnModel::addColumn);


        JTable table = new JTable(tableModel, columnModel);

        int lastIndex = tableModel.getColumnCount() - 1;
        table.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        table.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(table));

        TableRowSorter<RadniciTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        // TODO: Dodati polja radnika - ime + odgovarajuci tip
        newEntryButton.addActionListener(e -> {
            JTextField velKav = new JTextField();
            JTextField zasKav = new JTextField();
            JTextField brHranilica = new JTextField();
            JTextField stanKav = new JTextField();
            JTextField oznObl = new JTextField();

            JPanel panel = new JPanel(new GridLayout(0, 2));
            panel.add(new JLabel("Velicina Radnika: "));
            panel.add(velKav);
            panel.add(new JLabel("Zas kav: "));
            panel.add(zasKav);
            panel.add(new JLabel("Broj hranilica: "));
            panel.add(brHranilica);
            panel.add(new JLabel("Stan kav: "));
            panel.add(stanKav);
            panel.add(new JLabel("Ozn Obl:"));
            panel.add(oznObl);

            int result = JOptionPane.showConfirmDialog(
                    this, panel, "Dodaj novog radnika", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                // Parse and validate input, then add to service/model
                Long velKavLong = Long.parseLong(velKav.getText());
                String zasKavStr = zasKav.getText();
                Integer brHranilicaInt = Integer.parseInt(brHranilica.getText());
                String stanKavStr = stanKav.getText();
                String oznOblStr = oznObl.getText();

                // TODO: Napraviti constructor u Radnik koji prima sve parametre osim primary key jer se primary key generise na bazi
                Radnik novi = new Radnik();

                RadnikService.getInstance().create(novi);
                ((AbstractTableModel) table.getModel()).fireTableDataChanged();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
}
