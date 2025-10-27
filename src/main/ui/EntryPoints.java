package main.ui;

/**
 * Enum koji predstavlja glavne ulazne tacke u aplikaciji.
 */
public enum EntryPoints {
    ZIVOTINJE("Zivotinje"),
    KAVEZI("Kavezi"),
    RADNICI("Radnici"),
    RASPORED("Raspored");

    private String label;

    EntryPoints(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
