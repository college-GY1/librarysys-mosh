package KAN15;

public class Restaurant {
    private String name;
    private String cuisineType;
    private String address;
    private String phone;
    private User owner;

    public Restaurant(String name, String cuisineType, String address, String phone, User owner) {
        this.name = name;
        this.cuisineType = cuisineType;
        this.address = address;
        this.phone = phone;
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public User getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return "שם מסעדה: " + name + " | סוג מטבח: " + cuisineType + " | כתובת: " + address + " | טלפון: " + phone;
    }
}
