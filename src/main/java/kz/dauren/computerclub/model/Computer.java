package kz.dauren.computerclub.model;

public abstract class Computer {

    protected Long id;
    protected String name;
    protected boolean available;
    protected double pricePerHour;

    protected Computer(Long id, String name, boolean available, double pricePerHour) {
        this.id = id;
        this.name = name;
        this.available = available;
        this.pricePerHour = pricePerHour;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}