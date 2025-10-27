package main.ui.components.kavezcombo;

import javax.swing.*;
import java.awt.*;

/**
 * Cell editor za JTable koji koristi {@link KavezComboBox} za uređivanje ćelija.
 */
public class KavezCellEditor extends DefaultCellEditor {
    private KavezComboBox comboBox;

    public KavezCellEditor() {
        super(new JComboBox<>());
        this.comboBox = new KavezComboBox();
        this.editorComponent = comboBox;
        this.delegate = new EditorDelegate() {
            @Override
            public void setValue(Object value) {
                if (value instanceof Integer i) {
                    comboBox.setSelectedByBrKav(i);
                }
            }

            @Override
            public Object getCellEditorValue() {
                return comboBox.getSelectedBrKav();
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
