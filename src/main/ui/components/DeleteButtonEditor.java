package main.ui.components;

import main.ui.zivotinje.ZivotinjeTableModel;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;

public class DeleteButtonEditor extends DefaultCellEditor {
    private JButton button;
    private int row;
    private JTable table;

    public DeleteButtonEditor(JTable table) {
        super(new JCheckBox());
        this.table = table;
        button = new JButton("Izbriši");
        button.setFocusPainted(false);
        button.addActionListener(e -> {
            ((ZivotinjeTableModel) table.getModel()).setValueAt(null, row, 4);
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
