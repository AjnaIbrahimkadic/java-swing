package main.ui.components.vrstacombo;

import javax.swing.*;
import java.awt.*;

/**
 * Cell editor za JTable koji koristi {@link VrstaComboBox} za uređivanje ćelija.
 */
public class VrstaCellEditor extends DefaultCellEditor {
    private VrstaComboBox comboBox;

    public VrstaCellEditor() {
        super(new JComboBox<>());
        this.comboBox = new VrstaComboBox();
        this.editorComponent = comboBox;
        this.delegate = new EditorDelegate() {
            @Override
            public void setValue(Object value) {
                if (value instanceof Long l) {
                    comboBox.setSelectedByIdVrste(l);
                }
            }

            @Override
            public Object getCellEditorValue() {
                return comboBox.getSelectedIdVrste();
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
