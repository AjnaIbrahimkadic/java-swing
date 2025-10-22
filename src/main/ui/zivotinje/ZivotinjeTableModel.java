package main.ui.zivotinje;

import main.data.zivotinja.Zivotinja;
import main.data.zivotinja.ZivotinjaService;

import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class ZivotinjeTableModel extends AbstractTableModel implements TableModelListener {
    private static final List<String> COLUMNS = List.of("Ime", "Broj kaveza", "Tezina", "Godina dolaska", "Izbrisi");

    private static final Map<String, Function<Zivotinja, Object>> DATA_GETTERS = Map.of(
            "Ime", Zivotinja::getIme,
            "Godina dolaska", Zivotinja::getgDol,
            "Broj kaveza", Zivotinja::getBrKav,
            "Tezina", Zivotinja::getMasZiv,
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
        if (columnIndex == 0) {
            return String.class;
        }

        if (columnIndex == 1 || columnIndex == 2) {
            return Long.class;
        }

        if (columnIndex == 4) {
            return Object.class;
        }

        return Float.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 4 || columnIndex < 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Zivotinja zivotinja = data.get(rowIndex);
        Function<Zivotinja, Object> getter = DATA_GETTERS.get(COLUMNS.get(columnIndex));
        return getter.apply(zivotinja);
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (columnIndex == 4) {
            // Handle delete action
            Zivotinja zivotinja = data.get(rowIndex);
            service.delete(zivotinja.getMbr());
            data = service.getAll();
            // Notify table data changed
            return;
        }

        Zivotinja zivotinja = data.get(rowIndex);
        String columnName = COLUMNS.get(columnIndex);
        switch (columnName) {
            case "Ime" -> zivotinja.setIme((String) aValue);
            case "Broj kaveza" -> zivotinja.setBrKav((Long) aValue);
            case "Tezina" -> zivotinja.setMasZiv((Float) aValue);
            case "Godina dolaska" -> zivotinja.setgDol((Integer) aValue);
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
