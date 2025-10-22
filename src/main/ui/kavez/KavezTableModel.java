package main.ui.kavez;

import main.data.kavez.Kavez;
import main.data.kavez.KavezService;

import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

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
        if (columnIndex == 0 || columnIndex == 2 || columnIndex == 3) {
            return Long.class;
        }

        if (columnIndex == getColumnCount() - 1) {
            return Object.class;
        }

        return String.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex < COLUMNS.size() - 1;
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
            Kavez Kavez = data.get(rowIndex);
            service.delete(Kavez.getBrKav());
            data = service.getAll();
            // Notify table data changed
            return;
        }

        Kavez Kavez = data.get(rowIndex);
        String columnName = COLUMNS.get(columnIndex);
        switch (columnName) {
            case "Velicina kaveza" -> Kavez.setVelKav((Long) aValue);
            case "Zastita" -> Kavez.setZasKav((String) aValue);
            case "Broj hranilica" -> Kavez.setBrHranilica((Integer) aValue);
            case "Staniste kaveza" -> Kavez.setStanKav((String) aValue);
            case "Oznaka oblasti" -> Kavez.setOznObl((String) aValue);
        }

        fireTableCellUpdated(rowIndex, columnIndex);
    }

    @Override
    public void tableChanged(TableModelEvent e) {
        int row = e.getFirstRow();

        service.update(data.get(row));
        data = service.getAll();
    }
}
