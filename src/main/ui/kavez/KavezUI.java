package main.ui.kavez;

import main.data.kavez.Kavez;
import main.ui.EntryPoints;
import main.ui.components.deletebutton.DeleteButtonEditor;
import main.ui.components.deletebutton.DeleteButtonRenderer;
import main.ui.components.oblastcombo.OblastComboBox;

import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class KavezUI extends JFrame {

    public KavezUI() throws HeadlessException {
        super(EntryPoints.KAVEZI.getLabel());

        prepareGUI();
    }

    private void prepareGUI() {
        setLayout(new BorderLayout());

        // Top panel with title and button
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Pregled kaveza");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));
        JButton newEntryButton = new JButton("Dodaj novi kavez");
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(newEntryButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table setup
        KavezTableModel tableModel = new KavezTableModel();
        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();
        tableModel.getTableColumns().forEach(columnModel::addColumn);

        JTable table = new JTable(tableModel, columnModel);

        // Set up custom cell editors (including oblast dropdown)
        tableModel.setupTableColumns(table);

        int lastIndex = tableModel.getColumnCount() - 1;
        table.getColumnModel().getColumn(lastIndex).setCellRenderer(new DeleteButtonRenderer());
        table.getColumnModel().getColumn(lastIndex).setCellEditor(new DeleteButtonEditor(table));

        TableRowSorter<KavezTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        newEntryButton.addActionListener(e -> {
            JTextField velKav = new JTextField();
            JTextField zasKav = new JTextField();
            JTextField brHranilica = new JTextField();
            JTextField stanKav = new JTextField();
            OblastComboBox oznObl = new OblastComboBox(); // Use combo box instead of text field

            JPanel panel = new JPanel(new GridLayout(0, 2));
            panel.add(new JLabel("Velicina kaveza: "));
            panel.add(velKav);
            panel.add(new JLabel("Zas kav: "));
            panel.add(zasKav);
            panel.add(new JLabel("Broj hranilica: "));
            panel.add(brHranilica);
            panel.add(new JLabel("Stan kav: "));
            panel.add(stanKav);
            panel.add(new JLabel("Oblast:"));
            panel.add(oznObl);

            int result = JOptionPane.showConfirmDialog(
                    this, panel, "Dodaj novi kavez", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );
            if (result == JOptionPane.OK_OPTION) {
                // Parse and validate input, then add to service/model
                Long velKavLong = Long.parseLong(velKav.getText());
                String zasKavStr = zasKav.getText();
                Integer brHranilicaInt = Integer.parseInt(brHranilica.getText());
                String stanKavStr = stanKav.getText();
                String oznOblStr = oznObl.getSelectedOznObl(); // Get selected oblast code

                Kavez novi = new Kavez(velKavLong, zasKavStr, brHranilicaInt, stanKavStr, oznOblStr);

                tableModel.addRow(novi);
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
}
