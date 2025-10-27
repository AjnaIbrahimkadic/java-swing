package main.ui.components.oblastcombo;

import javax.swing.*;
import java.awt.*;

/**
 * Cell editor za JTable koji koristi {@link OblastComboBox} za uređivanje ćelija.
 */
public class OblastCellEditor extends DefaultCellEditor {
    private OblastComboBox comboBox;

    public OblastCellEditor() {
        super(new JComboBox<>());
        this.comboBox = new OblastComboBox();
        this.editorComponent = comboBox;
        this.delegate = new EditorDelegate() {
            @Override
            public void setValue(Object value) {
                if (value instanceof String s) {
                    comboBox.setSelectedByOznObl(s);
                }
            }

            @Override
            public Object getCellEditorValue() {
                return comboBox.getSelectedOznObl();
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
