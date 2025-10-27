package main.ui.kavez;

import main.data.kavez.Kavez;
import main.data.kavez.KavezService;
import main.ui.components.oblastcombo.OblastCellEditor;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Klasa sadrzi svu potrebnu logiku za tabelu kaveza. Isto tako, sadrzi i logiku za brisanje kaveza.
 */
public class KavezTableModel extends AbstractTableModel implements TableModelListener {
    private static final List<String> COLUMNS = List.of(
            "Velicina kaveza",
            "Zastita",
            "Broj hranilica",
            "Staniste kaveza",
            "Oznaka oblasti",
            "Izbrisi"
    );

    private static final Map<String, Function<Kavez, Object>> DATA_GETTERS = Map.of(
            COLUMNS.getFirst(), Kavez::getVelKav,
            COLUMNS.get(1), Kavez::getZasKav,
            COLUMNS.get(2), Kavez::getBrHranilica,
            COLUMNS.get(3), Kavez::getStanKav,
            COLUMNS.get(4), Kavez::getOznObl,
            "Izbrisi", z -> "Izbrisi"
    );

    private final KavezService service;
    private List<Kavez> data;

    public KavezTableModel() {
        this.service = KavezService.getInstance();
        this.data = service.getAll();
        this.addTableModelListener(this);
    }

    public List<TableColumn> getTableColumns() {
        List<TableColumn> tableColumns = new ArrayList<>();
        for (int i = 0; i < COLUMNS.size(); i++) {
            var column = new TableColumn(i, 100);
            column.setHeaderValue(COLUMNS.get(i));
            column.setResizable(true);

            tableColumns.add(column);
        }
        return tableColumns;
    }

    public void setupTableColumns(JTable table) {
        // Set up custom cell editor for oblast column (index 5)
        int oblastColumnIndex = 5; // "Oblast" column
        if (oblastColumnIndex < table.getColumnCount()) {
            table.getColumnModel().getColumn(oblastColumnIndex)
                    .setCellEditor(new OblastCellEditor());
        }
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.size();
    }

    @Override
    public String getColumnName(int columnIndex) {
        return COLUMNS.get(columnIndex);
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> Long.class;    // Broj kaveza
            case 1, 3 -> Integer.class; // Veličina, Br. hranilica
            case 2, 4, 5 -> String.class; // Zaštita, Stanište, Oblast
            case 6 -> Object.class;  // Delete button
            default -> Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Kavez Kavez = data.get(rowIndex);
        Function<Kavez, Object> getter = DATA_GETTERS.get(COLUMNS.get(columnIndex));
        return getter.apply(Kavez);
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (columnIndex == getColumnCount() - 1) {
            // Handle delete action
            Kavez kavez = data.get(rowIndex);
            service.delete(kavez.getBrKav());
            fireTableRowsDeleted(rowIndex, rowIndex);
            return;
        }

        Kavez kavez = data.get(rowIndex);
        String columnName = COLUMNS.get(columnIndex);
        switch (columnName) {
            case "Velicina kaveza" -> kavez.setVelKav((Long) aValue);
            case "Zastita" -> kavez.setZasKav((String) aValue);
            case "Broj hranilica" -> kavez.setBrHranilica((Integer) aValue);
            case "Staniste kaveza" -> kavez.setStanKav((String) aValue);
            case "Oznaka oblasti" -> kavez.setOznObl((String) aValue);
        }

        fireTableCellUpdated(rowIndex, columnIndex);
    }

    public void addRow(Kavez kavez) {
        // Add to service first
        service.create(kavez);

        // Notify that a row was inserted
        int newRowIndex = data.size() - 1;
        fireTableRowsInserted(newRowIndex, newRowIndex);
    }

    @Override
    public void tableChanged(TableModelEvent e) {
        int eventType = e.getType();
        int firstRow = e.getFirstRow();

        // Prevent infinite loops by temporarily removing this listener
        this.removeTableModelListener(this);

        try {
            switch (eventType) {
                case TableModelEvent.INSERT, TableModelEvent.DELETE -> data = service.getAll();
                case TableModelEvent.UPDATE -> {
                    int column = e.getColumn();
                    // Skip update if it's the delete button column or if row is out of bounds
                    if (column != getColumnCount() - 1 && firstRow >= 0 && firstRow < data.size()) {
                        Kavez kavez = data.get(firstRow);
                        service.update(kavez);
                        // Refresh data to ensure consistency
                        data = service.getAll();
                    }
                }
                default -> System.out.println("Unknown table event type: " + eventType);
            }
        } finally {
            // Re-add the listener
            this.addTableModelListener(this);
        }
    }
}
