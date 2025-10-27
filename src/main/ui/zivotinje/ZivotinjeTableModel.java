package main.ui.zivotinje;

import main.data.zivotinja.Zivotinja;
import main.data.zivotinja.ZivotinjaService;
import main.ui.components.kavezcombo.KavezCellEditor;
import main.ui.components.vrstacombo.VrstaCellEditor;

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
 * Klasa sadrzi svu potrebnu logiku za tabelu zivotinja. Isto tako, sadrzi i logiku za brisanje zivotinja.
 */
public class ZivotinjeTableModel extends AbstractTableModel implements TableModelListener {
    private static final List<String> COLUMNS = List.of("Ime", "Pol",
            "Godina dolaska",
            "Broj kaveza",
            "Tezina",
            "Vrsta",
            "Izbrisi");

    private static final Map<String, Function<Zivotinja, Object>> DATA_GETTERS = Map.of(
            "Ime", Zivotinja::getIme,
            "Pol", Zivotinja::getPol,
            "Godina dolaska", Zivotinja::getgDol,
            "Broj kaveza", Zivotinja::getBrKav,
            "Tezina", Zivotinja::getMasZiv,
            "Vrsta", Zivotinja::getIdVrste,
            "Izbrisi", z -> "Izbrisi"
    );

    private final ZivotinjaService service;
    private List<Zivotinja> data;

    public ZivotinjeTableModel() {
        this.service = ZivotinjaService.getInstance();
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
            case 0, 1 -> String.class;     // Ime, Pol
            case 2, 3 -> Integer.class; // Godina dolaska, Broj kaveza,
            case 4 -> Float.class;         // Tezina
            case 5 -> Long.class;          // Vrsta (ID vrste)
            case 6 -> Object.class;        // Delete button
            default -> Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Zivotinja zivotinja = data.get(rowIndex);
        Function<Zivotinja, Object> getter = DATA_GETTERS.get(COLUMNS.get(columnIndex));
        return getter.apply(zivotinja);
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (columnIndex == getColumnCount() - 1) {  // Updated delete column index
            // Handle delete action
            Zivotinja zivotinja = data.get(rowIndex);
            service.delete(zivotinja.getMbr());
            data = service.getAll();
            fireTableDataChanged();
            return;
        }

        Zivotinja zivotinja = data.get(rowIndex);
        String columnName = COLUMNS.get(columnIndex);
        switch (columnName) {
            case "Ime" -> zivotinja.setIme((String) aValue);
            case "Pol" -> zivotinja.setPol((String) aValue);
            case "Broj kaveza" -> zivotinja.setBrKav((Integer) aValue);
            case "Tezina" -> zivotinja.setMasZiv((Float) aValue);
            case "Godina dolaska" -> zivotinja.setgDol((Integer) aValue);
            case "Vrsta" -> zivotinja.setIdVrste((Long) aValue);
        }

        fireTableCellUpdated(rowIndex, columnIndex);
    }

    public void addRow(Zivotinja zivotinja) {
        // Add to service first
        service.create(zivotinja);

        // Refresh data from service
        data = service.getAll();

        // Notify that a row was inserted
        int newRowIndex = data.size() - 1;
        fireTableRowsInserted(newRowIndex, newRowIndex);
    }

    public void setupTableColumns(JTable table) {
        // Set up custom cell editor for pol column (index 1)
        int polColumnIndex = 1; // "Pol" column
        if (polColumnIndex < table.getColumnCount()) {
            table.getColumnModel().getColumn(polColumnIndex)
                    .setCellEditor(new main.ui.components.polcombo.PolCellEditor());
        }

        // Set up custom cell editor for kavez column (index 2)
        int kavezColumnIndex = 3; // "Broj kaveza" column
        if (kavezColumnIndex < table.getColumnCount()) {
            table.getColumnModel().getColumn(kavezColumnIndex)
                    .setCellEditor(new KavezCellEditor());
        }

        // Set up custom cell editor for vrsta column (index 5)
        int vrstaColumnIndex = 5; // "Vrsta" column
        if (vrstaColumnIndex < table.getColumnCount()) {
            table.getColumnModel().getColumn(vrstaColumnIndex)
                    .setCellEditor(new VrstaCellEditor());
        }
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
                        Zivotinja zivotinja = data.get(firstRow);
                        service.update(zivotinja);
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
