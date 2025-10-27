package main.ui.components.polcombo;

import javax.swing.*;
import java.awt.*;

/**
 * ComboBox za izbor pola (muški/ženski) sa prilagođenim prikazom.
 */
public class PolComboBox extends JComboBox<String> {

    private static final String MUSKI = "M";
    private static final String ZENSKI = "Z";

    public PolComboBox() {
        setupPolOptions();
        setRenderer(new PolComboBoxRenderer());
    }

    private void setupPolOptions() {
        // Clear existing items
        removeAllItems();

        // Add empty option for new entries
        addItem(null);

        // Add gender options
        addItem(MUSKI);
        addItem(ZENSKI);
    }

    public String getSelectedPol() {
        return (String) getSelectedItem();
    }

    public void setSelectedPol(String pol) {
        if (pol == null) {
            setSelectedIndex(0); // Select empty option
            return;
        }

        setSelectedItem(pol);
    }

    // Custom renderer to display user-friendly text
    private static class PolComboBoxRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                                                      int index, boolean isSelected, boolean cellHasFocus) {

            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (value == null) {
                setText("-- Izaberite pol --");
            } else {
                String displayText = switch ((String) value) {
                    case MUSKI -> "Muški";
                    case ZENSKI -> "Ženski";
                    default -> (String) value;
                };
                setText(displayText);
            }

            return this;
        }
    }
}
