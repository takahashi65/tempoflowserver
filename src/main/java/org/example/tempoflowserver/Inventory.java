package org.example.tempoflowserver;

public class Inventory {

    String name;
    String unit;

    int stock;
    int yesterdayStock;

    public Inventory(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }
    public int getStock() {
        return stock;
    }
}
