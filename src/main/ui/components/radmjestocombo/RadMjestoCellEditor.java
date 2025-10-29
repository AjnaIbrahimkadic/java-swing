package main.ui.components.radmjestocombo;


import javax.swing.*;
import java.awt.*;

/**
 * Cell editor za JTable koji koristi {@link RadMjestoComboBox} za uređivanje ćelija.
 */
public class RadMjestoCellEditor extends DefaultCellEditor {
    private RadMjestoComboBox comboBox;

    public RadMjestoCellEditor() {
        super(new JComboBox<>());
        this.comboBox = new RadMjestoComboBox();
        this.editorComponent = comboBox;
        this.delegate = new EditorDelegate() {
            @Override
            public void setValue(Object value) {
                if (value instanceof Integer l) {
                    comboBox.setSelectedBySifRadMj(l);
                }
            }

            @Override
            public Object getCellEditorValue() {
                return comboBox.getSelectedSifRadMj();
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
