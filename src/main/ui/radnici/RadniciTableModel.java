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
    // TODO: Dodati kolone radnika, tj. imena kolona, zadnja je uvijek brisanje i ostaje kao i ovdje
    private static final List<String> COLUMNS = List.of(
            "Velicina Radnika",
            "Zastita",
            "Broj hranilica",
            "Staniste Radnika",
            "Oznaka oblasti",
            "Izbrisi"
    );

    // TODO: Dodati odgovarajuce gettere za svaku kolonu
    private static final Map<String, Function<Radnik, Object>> DATA_GETTERS = Map.of(
            COLUMNS.getFirst(), Radnik::getDatRod,
            COLUMNS.get(1), Radnik::getGodZap,
            COLUMNS.get(2), Radnik::getMbrUp,
            COLUMNS.get(3), Radnik::getPrezUp,
            COLUMNS.get(4), Radnik::getImeUp,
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
        Radnik Radnik = data.get(rowIndex);
        Function<Radnik, Object> getter = DATA_GETTERS.get(COLUMNS.get(columnIndex));
        return getter.apply(Radnik);
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (columnIndex == getColumnCount() - 1) {
            // Handle delete action
            Radnik Radnik = data.get(rowIndex);
            service.delete(Radnik.getMbrUp());
            data = service.getAll();
            // Notify table data changed
            return;
        }

        Radnik Radnik = data.get(rowIndex);
        String columnName = COLUMNS.get(columnIndex);
        switch (columnName) {
            // TODO: Dodati odgovarajuce settere za svaku kolonu u zavisnosti od imena kolone - pratiti getter s pocetka
            case "Broj hranilica" -> Radnik.setImeUp((String) aValue);
            case "Staniste Radnika" -> Radnik.setPrezUp((String) aValue);
            case "Oznaka oblasti" -> Radnik.setZvanje((String) aValue);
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
