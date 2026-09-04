package KAN26;

public class User {
    private String username;
    private String password;
    private String phone;
    private String email;
    private boolean isRestaurantOwner;
    private boolean isVIP;
    private Dish[] cart;
    private int cartCount;

    public User(String username, String password, String phone, String email, boolean isRestaurantOwner, boolean isVIP) {
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.email = email;
        this.isRestaurantOwner = isRestaurantOwner;
        this.isVIP = isVIP;
        this.cart = new Dish[10];
        this.cartCount = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public boolean isRestaurantOwner() {
        return isRestaurantOwner;
    }

    public boolean isVIP() {
        return isVIP;
    }

    public boolean checkPassword(String pass) {
        if (this.password == null || pass == null) {
            return false;
        }
        return this.password.equals(pass);
    }

    public boolean addToCart(Dish dish) {
        if (dish == null) {
            return false;
        }
        if (cartCount >= cart.length) {
            return false;
        }
        cart[cartCount] = dish;
        cartCount++;
        return true;
    }

    public Dish[] getCart() {
        return cart;
    }

    public int getCartCount() {
        return cartCount;
    }

    public void clearCart() {
        for (int i = 0; i < cartCount; i++) {
            cart[i] = null;
        }
        this.cartCount = 0;
    }

    @Override
    public String toString() {
        String type;
        if (isRestaurantOwner) {
            type = "בעל מסעדה";
        } else if (isVIP) {
            type = "לקוח VIP";
        } else {
            type = "לקוח רגיל";
        }
        return "שם משתמש: " + username + " | טלפון: " + phone + " | אימייל: " + email + " | סוג: " + type;
    }
}
