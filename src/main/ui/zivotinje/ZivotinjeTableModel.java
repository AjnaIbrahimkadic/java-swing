package main.ui.zivotinje;

import main.data.zivotinja.Zivotinja;

import javax.swing.event.TableModelListener;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.function.Function;

public class ZivotinjeTableModel implements TableModel {
    private static final List<String> COLUMNS = List.of("Ime", "Godina dolaska", "Broj kaveza", "Tezina");
    private static final Map<String, Function<Zivotinja, Object>> DATA_GETTERS = Map.of(
            "Ime", Zivotinja::getIme,
            "Godina dolaska", Zivotinja::getgDol,
            "Broj kaveza", Zivotinja::getBrKav,
            "Tezina", Zivotinja::getMasZiv
    );

    private List<Zivotinja> data;

    public ZivotinjeTableModel(List<Zivotinja> data) {
        this.data = data;
    }

    public Vector<TableColumn> getTableColumns() {
        Vector<TableColumn> tableColumns = new Vector<>();
        for (int i = 0; i < COLUMNS.size(); i++) {
            tableColumns.add(new TableColumn(i, 100));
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

        return Float.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Zivotinja zivotinja = data.get(rowIndex);
        Function<Zivotinja, Object> getter = DATA_GETTERS.get(COLUMNS.get(columnIndex));
        return getter.apply(zivotinja);
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    }

    @Override
    public void addTableModelListener(TableModelListener l) {

    }

    @Override
    public void removeTableModelListener(TableModelListener l) {

    }
}
