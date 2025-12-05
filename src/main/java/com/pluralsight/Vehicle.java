package com.pluralsight;

public class Vehicle {
    private long id;           // NEW: DB primary key
    private String vin;        // optional if your schema uses VIN text and not numeric PK
    private String make;
    private String model;
    private int year;
    private String color;
    private int odometer;
    private double price;

    public Vehicle() {}

    public Vehicle(long id, String vin, String make, String model, int year, String color, int odometer, double price) {
        this.id = id;
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.odometer = odometer;
        this.price = price;
    }

    // getters/setters...
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getOdometer() { return odometer; }
    public void setOdometer(int odometer) { this.odometer = odometer; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override public String toString() {
        return "%d %s %s (%s) %dmi $%.2f".formatted(year, make, model, color, odometer, price);
    }
}
