package main.ui.components.polcombo;

import javax.swing.*;
import java.awt.*;

public class PolCellEditor extends DefaultCellEditor {
    private PolComboBox comboBox;

    public PolCellEditor() {
        super(new JComboBox<>());
        this.comboBox = new PolComboBox();
        this.editorComponent = comboBox;
        this.delegate = new EditorDelegate() {
            @Override
            public void setValue(Object value) {
                if (value instanceof String string) {
                    comboBox.setSelectedPol(string);
                }
            }

            @Override
            public Object getCellEditorValue() {
                return comboBox.getSelectedPol();
            }
        };

        comboBox.addActionListener(e -> delegate.stopCellEditing());
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        delegate.setValue(value);
        return editorComponent;
    }
}
