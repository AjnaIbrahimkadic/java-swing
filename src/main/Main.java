package main;

import main.data.zivotinja.Zivotinja;
import main.data.zivotinja.ZivotinjaService;
import main.ui.IndexUI;

import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ZivotinjaService service = ZivotinjaService.getInstance();

        List<Zivotinja> results = service.getAll();

        Zivotinja a = new Zivotinja();
        a.setIme("Teo");
        a.setgRod(2020);
        a.setgDol(2021);
        a.setBrKart(2L);
        a.setBrKav(3L);
        a.setDatVak(new Date(System.currentTimeMillis()));
        a.setPol("FEMALE");
        a.setIdVrste(4L);
        a.setMasZiv(345.64f);
        service.create(a);

        results = service.getAll();

        IndexUI indexUI = new IndexUI();
        indexUI.showUI();
    }
}
