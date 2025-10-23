package main.ui.radnici;

import main.data.radnik.Radnik;
import main.data.radnik.RadnikService;

import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;


public class RadniciTableModel extends AbstractTableModel implements TableModelListener {

    private static final List<String> COLUMNS = List.of("Ime", "Prezime", "Godina zaposlenja", "Zvanje", "Izbrisi");
    // DONE: Dodati kolone radnika, tj. imena kolona, zadnja je uvijek brisanje i ostaje kao i ovdje


    // DONE: Dodati odgovarajuce gettere za svaku kolonu
    private static final Map<String, Function<Radnik, Object>> DATA_GETTERS = Map.of(

            COLUMNS.getFirst(), Radnik::getImeUp,
            // COLUMNS.get(1), Radnik::getImeUp,
            COLUMNS.get(1), Radnik::getPrezUp,
            COLUMNS.get(2), Radnik::getGodZap,
            COLUMNS.get(3), Radnik::getZvanje,
            "Izbrisi", z -> "Izbrisi"
    );

    private final RadnikService service;
    private List<Radnik> data;

    public RadniciTableModel() {
        this.service = RadnikService.getInstance();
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
        // TODO: Vratiti odgovarajuci tip podataka za svaku kolonu
        if (columnIndex == 2) {
            return Integer.class;
        }

        if (columnIndex == getColumnCount() - 1) {
            return Object.class;
        }

        return String.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Radnik Radnik = data.get(rowIndex);
        Function<Radnik, Object> getter = DATA_GETTERS.get(COLUMNS.get(columnIndex));
        return getter.apply(Radnik);
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (columnIndex == getColumnCount() - 1) {
            // Handle delete action
            Radnik radnik = data.get(rowIndex);
            service.delete(radnik.getMbrUp());
            data = service.getAll();
            // Notify table data changed
            fireTableRowsDeleted(rowIndex, rowIndex);
            return;
        }

        Radnik radnik = data.get(rowIndex);
        String columnName = COLUMNS.get(columnIndex);
        switch (columnName) {
            // TODO: Dodati odgovarajuce settere za svaku kolonu u zavisnosti od imena kolone - pratiti getter s pocetka
            case "Ime" -> radnik.setImeUp((String) aValue);
            case "Prezime" -> radnik.setPrezUp((String) aValue);
            case "Godina zaposlenja" -> radnik.setGodZap((Integer) aValue);
            case "Zvanje" -> radnik.setZvanje((String) aValue);
        }

        fireTableCellUpdated(rowIndex, columnIndex);
    }

    public void addRow(Radnik radnik) {
        // Add to service first
        service.create(radnik);

        // Refresh data from service
        data = service.getAll();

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
                        Radnik radnik = data.get(firstRow);
                        service.update(radnik);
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
