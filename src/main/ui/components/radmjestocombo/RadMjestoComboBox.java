package main.ui.components.radmjestocombo;


import main.data.RadMjesto.RadMjesto;
import main.data.RadMjesto.RadMjestoService;

import javax.swing.*;
import java.util.List;


/**
 * ComboBox komponenta za izbor vrste iz baze podataka.
 */
public class RadMjestoComboBox extends JComboBox<RadMjesto> {
    private final RadMjestoService radMjestoService;

    public RadMjestoComboBox() {
        this.radMjestoService = RadMjestoService.getInstance();
        loadRadMjestoData();
    }

    private void loadRadMjestoData() {
        // Clear existing items
        removeAllItems();

        // Load RadMjesto data from database
        List<RadMjesto> radMj = radMjestoService.getAll();

        // Add empty option for new entries
        addItem(null);

        // Add all vrste to combo box
        for (RadMjesto radMjesto : radMj) {
            addItem(radMjesto);
        }
    }

    public Integer getSelectedSifRadMj() {
        RadMjesto selected = (RadMjesto) getSelectedItem();
        return selected != null ? selected.getSifRadMj() : null;
    }

    public void setSelectedBySifRadMj(Integer sifRadMj) {
        if (sifRadMj == null) {
            setSelectedIndex(0); // Select empty option
            return;
        }

        for (int i = 0; i < getItemCount(); i++) {
            RadMjesto radMjesto = getItemAt(i);
            if (radMjesto != null && sifRadMj.equals(radMjesto.getSifRadMj())) {
                setSelectedIndex(i);
                return;
            }
        }
    }
}
