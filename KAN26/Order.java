package KAN26;

public class Order {
    private int orderNumber;
    private User customer;
    private Dish[] dishes;
    private int dishCount;
    private double totalPrice;
    private String dateTime;
    private String status;

    public Order(int orderNumber, User customer, Dish[] cartDishes, int count, String dateTime) {
        this.orderNumber = orderNumber;
        this.customer = customer;
        this.dishCount = count;
        this.dateTime = dateTime;
        this.status = "Active";
        this.dishes = new Dish[count];
        this.totalPrice = 0.0;
        for (int i = 0; i < count; i++) {
            this.dishes[i] = cartDishes[i];
            if (cartDishes[i] != null) {
                this.totalPrice += cartDishes[i].getPrice();
            }
        }
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public User getCustomer() {
        return customer;
    }

    public Dish[] getDishes() {
        return dishes;
    }

    public int getDishCount() {
        return dishCount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        String customerName = (customer != null) ? customer.getUsername() : "Unknown";
        StringBuilder sb = new StringBuilder();
        sb.append("Order #").append(orderNumber).append(" | Customer: ").append(customerName).append(" | Date: ").append(dateTime).append("\n");
        sb.append("Dishes:\n");
        for (int i = 0; i < dishCount; i++) {
            if (dishes[i] != null) {
                sb.append("- ").append(dishes[i].getName()).append(" (").append(dishes[i].getPrice()).append(" NIS)\n");
            }
        }
        sb.append("Total: ").append(totalPrice).append(" NIS | Status: ").append(status).append(".");
        return sb.toString();
    }
}
