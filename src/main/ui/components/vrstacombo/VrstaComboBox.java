package main.ui.components.vrstacombo;

import main.data.vrsta.Vrsta;
import main.data.vrsta.VrstaService;

import javax.swing.*;
import java.util.List;

/**
 * ComboBox komponenta za izbor vrste iz baze podataka.
 */
public class VrstaComboBox extends JComboBox<Vrsta> {
    private final VrstaService vrstaService;

    public VrstaComboBox() {
        this.vrstaService = VrstaService.getInstance();
        loadVrstaData();
    }

    private void loadVrstaData() {
        // Clear existing items
        removeAllItems();

        // Load vrsta data from database
        List<Vrsta> vrste = vrstaService.getAll();

        // Add empty option for new entries
        addItem(null);

        // Add all vrste to combo box
        for (Vrsta vrsta : vrste) {
            addItem(vrsta);
        }
    }

    public Long getSelectedIdVrste() {
        Vrsta selected = (Vrsta) getSelectedItem();
        return selected != null ? selected.getIdVrste() : null;
    }

    public void setSelectedByIdVrste(Long idVrste) {
        if (idVrste == null) {
            setSelectedIndex(0); // Select empty option
            return;
        }

        for (int i = 0; i < getItemCount(); i++) {
            Vrsta vrsta = getItemAt(i);
            if (vrsta != null && idVrste.equals(vrsta.getIdVrste())) {
                setSelectedIndex(i);
                return;
            }
        }
    }
}
