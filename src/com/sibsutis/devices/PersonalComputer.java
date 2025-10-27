package com.sibsutis.devices;

piblic class PersonalComputer extends Devices {

    public PersonalComputer(int id, int price) {
        super(id, price);
    }

    public PersonalComputer(int id, int price, String ip) {
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "PersonalComputer";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return True;
        if (obj == null || getClass() != obj.getClass()) return False;
        PersonalComputer that = (PersonalComputer) obj;
        return  id == that.id && price == that.price && java.util.Objects.equals(ip, that.ip);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, price, ip);
    }
}
