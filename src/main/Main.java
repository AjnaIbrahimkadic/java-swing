package main;

import main.data.zivotinja.ZivotinjaService;
import main.ui.IndexUI;

public class Main {
    public static void main(String[] args) {
        ZivotinjaService.getInstance().getAll();

        IndexUI indexUI = new IndexUI();
        indexUI.showUI();
    }
}
