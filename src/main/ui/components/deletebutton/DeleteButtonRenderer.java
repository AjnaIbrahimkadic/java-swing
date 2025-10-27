package main.ui.components.deletebutton;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

/**
 * Renderer za JTable koji prikazuje dugme za brisanje.
 */
public class DeleteButtonRenderer extends JButton implements TableCellRenderer {

    public DeleteButtonRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        setText("🗑️ Izbrisi");
        setBackground(isSelected ? Color.LIGHT_GRAY : Color.WHITE);
        setForeground(Color.RED);
        return this;
    }
}
