package com.sibsutis.devices;
import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected int id;
    protected int price;
    protected String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    public Device(int id, int price) {
        this.id = id;
        this.price = price;
        this.ip = null;
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public String ip() {
        return ip;
    }

    @Override
    public String print() {
        return "Device id = " + id + ", price = " + price + ", ip = " + ip;
    }

    public abstract String getDeviceType();
}
