package com.sibsutis.devices;

public class Phone extends Devices {
    public Phone(int id, int price) {
        super(id, price);
    }

    public Phone(int id, int price, String ip) {
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return True;
        if (obj == null || getClass() != obj.getClass()) return False;
        Phone that = (Phone) obj;
        return  id == that.id && price == that.price && java.util.Objects.equals(ip, that.ip);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, price, ip);
    }

}
