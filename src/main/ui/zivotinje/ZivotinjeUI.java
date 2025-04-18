package main.ui.zivotinje;

import main.data.zivotinja.ZivotinjaService;
import main.ui.EntryPoints;

import javax.swing.*;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class ZivotinjeUI extends JFrame {

    public ZivotinjeUI() throws HeadlessException {
        super(EntryPoints.ZIVOTINJE.getLabel());

        prepareGUI();
    }

    private void prepareGUI() {
        ZivotinjaService zivotinjaService = ZivotinjaService.getInstance();

        ZivotinjeTableModel tableModel = new ZivotinjeTableModel(zivotinjaService.getAll());

        DefaultTableColumnModel columnModel = new DefaultTableColumnModel();
        tableModel.getTableColumns().forEach(columnModel::addColumn);

        JTable table = new JTable(tableModel, columnModel);

        JTableHeader header = new JTableHeader(columnModel);
        header.setResizingAllowed(true);
        table.setTableHeader(header);

        this.add(table);
    }
}
