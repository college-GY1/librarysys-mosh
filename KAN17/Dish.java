package KAN17;

public class Dish {
    private Restaurant restaurant;
    private String name;
    private String description;
    private String category;
    private double price;
    private boolean isAvailable;

    public Dish(Restaurant restaurant, String name, String description, String category, double price, boolean isAvailable) {
        this.restaurant = restaurant;
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        String statusStr = isAvailable ? "Available" : "Not Available";
        String resName = (restaurant != null) ? restaurant.getName() : "Unknown";
        String resCuisine = (restaurant != null) ? restaurant.getCuisineType() : "Unknown";
        String ownerName = (restaurant != null && restaurant.getOwner() != null) ? restaurant.getOwner().getUsername() : "Unknown";
        String ownerPhone = (restaurant != null && restaurant.getOwner() != null) ? restaurant.getOwner().getPhone() : "Unknown";
        StringBuilder sb = new StringBuilder();
        sb.append("Category: ").append(category).append("\n");
        sb.append("Dish: ").append(name).append(" | Restaurant: ").append(resName).append(" (").append(resCuisine).append(").\n");
        sb.append("Description: ").append(description).append(".\n");
        sb.append("Price: ").append(price).append(" NIS | Status: ").append(statusStr).append(".\n");
        sb.append("Contact: ").append(ownerName).append(", Phone: ").append(ownerPhone).append(" (restaurant owner).");
        return sb.toString();
    }
}
