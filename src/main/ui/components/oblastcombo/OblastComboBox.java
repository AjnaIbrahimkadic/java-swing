package main.ui.components.oblastcombo;

import main.data.oblast.Oblast;
import main.data.oblast.OblastService;

import javax.swing.*;
import java.util.List;

/**
 * ComboBox komponenta za izbor oblasti iz baze podataka.
 */
public class OblastComboBox extends JComboBox<Oblast> {
    private final OblastService oblastService;

    public OblastComboBox() {
        this.oblastService = OblastService.getInstance();
        loadOblastData();
    }

    private void loadOblastData() {
        // Clear existing items
        removeAllItems();

        // Load oblast data from database
        List<Oblast> oblasti = oblastService.getAll();

        // Add empty option for new entries
        addItem(null);

        // Add all oblasti to combo box
        for (Oblast oblast : oblasti) {
            addItem(oblast);
        }
    }

    public String getSelectedOznObl() {
        Oblast selected = (Oblast) getSelectedItem();
        return selected != null ? selected.getOznObl() : null;
    }

    public void setSelectedByOznObl(String oznObl) {
        if (oznObl == null) {
            setSelectedIndex(0); // Select empty option
            return;
        }

        for (int i = 0; i < getItemCount(); i++) {
            Oblast oblast = getItemAt(i);
            if (oblast != null && oznObl.equals(oblast.getOznObl())) {
                setSelectedIndex(i);
                return;
            }
        }
    }
}
