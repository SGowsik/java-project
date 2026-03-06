package org.example;

import java.io.Serializable;

public class Productcontroller implements Serializable {

    private int id;
    private String name;
    private double price;

    public Productcontroller() {}

    public Productcontroller(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}