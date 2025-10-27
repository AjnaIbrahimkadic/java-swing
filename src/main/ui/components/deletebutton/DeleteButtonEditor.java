package main.ui.components.deletebutton;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;

/**
 * Cell editor za JTable koji prikazuje dugme za brisanje.
 */
public class DeleteButtonEditor extends DefaultCellEditor {
    private JButton button;
    private int row;

    public DeleteButtonEditor(JTable table) {
        super(new JCheckBox());
        button = new JButton("Izbriši");
        button.setFocusPainted(false);
        button.addActionListener(e -> {
            table.getModel().setValueAt(null, row, table.getColumnCount() - 1);
            fireEditingStopped();
            ((AbstractTableModel) table.getModel()).fireTableDataChanged();
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {
        this.row = row;
        return button;
    }
}
