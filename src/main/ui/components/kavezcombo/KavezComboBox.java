package main.ui.components.kavezcombo;

import main.data.kavez.Kavez;
import main.data.kavez.KavezService;

import javax.swing.*;
import java.util.List;

/**
 * ComboBox komponenta za izbor kaveza iz baze podataka.
 */
public class KavezComboBox extends JComboBox<Kavez> {
    private final KavezService kavezService;

    public KavezComboBox() {
        this.kavezService = KavezService.getInstance();
        loadKavezData();
    }

    private void loadKavezData() {
        // Clear existing items
        removeAllItems();

        // Load kavez data from database
        List<Kavez> kavezi = kavezService.getAll();

        // Add empty option for new entries
        addItem(null);

        // Add all kavez to combo box
        for (Kavez kavez : kavezi) {
            addItem(kavez);
        }
    }

    public void refreshData() {
        loadKavezData();
    }

    public Integer getSelectedBrKav() {
        Kavez selected = (Kavez) getSelectedItem();
        return selected != null ? selected.getBrKav() : null;
    }

    public void setSelectedByBrKav(Integer brKav) {
        if (brKav == null) {
            setSelectedIndex(0); // Select empty option
            return;
        }

        for (int i = 0; i < getItemCount(); i++) {
            Kavez kavez = getItemAt(i);
            if (kavez != null && brKav.equals(kavez.getBrKav())) {
                setSelectedIndex(i);
                return;
            }
        }
    }
}
