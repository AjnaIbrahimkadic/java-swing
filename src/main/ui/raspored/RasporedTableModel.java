package main.ui.raspored;

import main.data.raspored.RadnikVrstaAssignment;
import main.data.raspored.RasporedService;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Klasa sadrzi svu potrebnu logiku za tabelu rasporeda radnika i vrsta. Isto tako, sadrzi i logiku za brisanje veze radnik-vrsta.
 */
public class RasporedTableModel extends AbstractTableModel {
    private final String[] columnNames = {"ID Radnik", "Ime&Prezime", "Vrsta", "Akcija"};
    private List<RadnikVrstaAssignment> data;

    public RasporedTableModel() {
        this.data = new ArrayList<>();
        loadData();
    }

    private void loadData() {
        this.data = RasporedService.getInstance().getAllAssignments();
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        RadnikVrstaAssignment assignment = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> assignment.getMbrUp();
            case 1 -> assignment.getImeUp() + " " + assignment.getPrezUp();
            case 2 -> assignment.getVrstaId() + " - " + assignment.getImeVrste();
            case 3 -> "🗑️"; // Delete button
            default -> null;
        };
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 3) {
            return String.class; // For delete button
        }
        return super.getColumnClass(columnIndex);
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == getColumnCount() - 1; // Only delete button is editable
    }

    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        // No direct editing allowed except for delete action
        if (columnIndex == getColumnCount() - 1) {  // Updated delete column index
            // Handle delete action
            RadnikVrstaAssignment assignment = data.get(rowIndex);
            RasporedService.getInstance().deleteAssignment(assignment.getMbrUp(), assignment.getVrstaId());
            loadData();
            fireTableDataChanged();
        }
    }

    public RadnikVrstaAssignment getAssignmentAt(int rowIndex) {
        return data.get(rowIndex);
    }

    public void removeRow(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < data.size()) {
            data.remove(rowIndex);
            fireTableRowsDeleted(rowIndex, rowIndex);
        }
    }

    public void refreshData() {
        loadData();
    }
}

