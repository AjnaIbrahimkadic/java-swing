package main.ui;

public enum EntryPoints {
    ZIVOTINJE("Zivotinje"),
    KAVEZI("Kavezi"),
    RADNICI("Radnici");

    private String label;

    EntryPoints(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
