package KAN26;

import java.util.Scanner;

public class RestaurantSystem {
    private User[] users;
    private int userCount;
    private Restaurant[] restaurants;
    private int restaurantCount;
    private Dish[] dishes;
    private int dishCount;
    private Order[] orders;
    private int orderCount;
    private Scanner scanner;

    public RestaurantSystem() {
        this.users = new User[100];
        this.userCount = 0;
        this.restaurants = new Restaurant[50];
        this.restaurantCount = 0;
        this.dishes = new Dish[200];
        this.dishCount = 0;
        this.orders = new Order[100];
        this.orderCount = 0;
        this.scanner = new Scanner(System.in);
    }

    public Restaurant findRestaurantByOwner(User user) {
        if (user == null) {
            return null;
        }
        for (int i = 0; i < restaurantCount; i++) {
            if (restaurants[i] != null && restaurants[i].getOwner() == user) {
                return restaurants[i];
            }
        }
        return null;
    }

    public boolean addNewDish(User user) {
        Restaurant restaurant = findRestaurantByOwner(user);
        if (restaurant == null) {
            System.out.println("שגיאה: לא נמצאה מסעדה המשויכת לחשבון זה.");
            return false;
        }
        int ownerDishesCount = 0;
        for (int i = 0; i < dishCount; i++) {
            if (dishes[i] != null && dishes[i].getRestaurant() == restaurant) {
                ownerDishesCount++;
            }
        }
        if (ownerDishesCount >= 20) {
            System.out.println("שגיאה: הגעת למקסימום המותר של 20 מנות עבור מסעדה זו.");
            return false;
        }
        if (dishCount >= dishes.length) {
            System.out.println("שגיאה: זיכרון המנות של המערכת מלא לחלוטין.");
            return false;
        }
        System.out.println();
        System.out.println("--- הוספת מנה חדשה למסעדה: " + restaurant.getName() + " ---");
        String category = "";
        while (true) {
            System.out.println("בחר קטגוריית מנה:");
            System.out.println("1. ראשונה");
            System.out.println("2. עיקרית");
            System.out.println("3. תוספת");
            System.out.println("4. קינוח");
            System.out.println("5. שתייה");
            System.out.print("הקש את מספר הקטגוריה (1-5): ");
            String catChoice = scanner.nextLine().trim();
            if (catChoice.equals("1")) {
                category = "ראשונה";
                break;
            } else if (catChoice.equals("2")) {
                category = "עיקרית";
                break;
            } else if (catChoice.equals("3")) {
                category = "תוספת";
                break;
            } else if (catChoice.equals("4")) {
                category = "קינוח";
                break;
            } else if (catChoice.equals("5")) {
                category = "שתייה";
                break;
            } else {
                System.out.println("בחירה לא תקינה, אנא בחר מספר בין 1 ל-5.");
            }
        }
        String name = "";
        while (true) {
            System.out.print("הזן שם מנה: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println("שם המנה אינו יכול להיות ריק.");
        }
        String description = "";
        while (true) {
            System.out.print("הזן תיאור מנה: ");
            description = scanner.nextLine().trim();
            if (!description.isEmpty()) {
                break;
            }
            System.out.println("תיאור המנה אינו יכול להיות ריק.");
        }
        double price = 0.0;
        while (true) {
            System.out.print("הזן מחיר מנה בשקלים (לדוגמה: 45.0): ");
            String priceStr = scanner.nextLine().trim();
            try {
                price = Double.parseDouble(priceStr);
                if (price > 0) {
                    break;
                } else {
                    System.out.println("המחיר חייב להיות מספר חיובי גדול מ-0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("ערך לא תקין, אנא הזן מספר חוקי.");
            }
        }
        boolean isAvailable = true;
        while (true) {
            System.out.print("האם המנה זמינה כרגע להזמנה? (1 - כן, 2 - לא): ");
            String availChoice = scanner.nextLine().trim();
            if (availChoice.equals("1")) {
                isAvailable = true;
                break;
            } else if (availChoice.equals("2")) {
                isAvailable = false;
                break;
            } else {
                System.out.println("בחירה לא תקינה, אנא הקש 1 או 2.");
            }
        }
        Dish newDish = new Dish(restaurant, name, description, category, price, isAvailable);
        dishes[dishCount] = newDish;
        dishCount++;
        System.out.println("המנה '" + name + "' נוספה בהצלחה לתפריט המסעדה!");
        return true;
    }

    public void removeDish(User user) {
        Restaurant restaurant = findRestaurantByOwner(user);
        if (restaurant == null) {
            System.out.println("שגיאה: לא נמצאה מסעדה המשויכת לחשבון זה.");
            return;
        }
        Dish[] ownerDishes = new Dish[20];
        int[] originalIndices = new int[20];
        int ownerDishCount = 0;
        for (int i = 0; i < dishCount; i++) {
            if (dishes[i] != null && dishes[i].getRestaurant() == restaurant) {
                ownerDishes[ownerDishCount] = dishes[i];
                originalIndices[ownerDishCount] = i;
                ownerDishCount++;
            }
        }
        if (ownerDishCount == 0) {
            System.out.println("לא הוספת מנות למסעדה שלך עדיין.");
            return;
        }
        System.out.println();
        System.out.println("--- רשימת המנות במסעדה שלך: " + restaurant.getName() + " ---");
        for (int i = 0; i < ownerDishCount; i++) {
            String status = ownerDishes[i].isAvailable() ? "זמין" : "לא זמין";
            System.out.println((i + 1) + ". " + ownerDishes[i].getName() + " | קטגוריה: " + ownerDishes[i].getCategory() + " | מחיר: " + ownerDishes[i].getPrice() + " NIS | סטטוס: " + status);
        }
        int choice = -1;
        while (true) {
            System.out.print("בחר את מספר המנה שברצונך להסיר (1-" + ownerDishCount + ", או 0 לביטול): ");
            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
                if (choice == 0) {
                    System.out.println("פעולת ההסרה בוטלה.");
                    return;
                } else if (choice >= 1 && choice <= ownerDishCount) {
                    break;
                } else {
                    System.out.println("מספר מחוץ לטווח, אנא בחר מספר בין 1 ל-" + ownerDishCount + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("קלט לא תקין, אנא הזן מספר שלם.");
            }
        }
        int targetIndex = originalIndices[choice - 1];
        String removedName = dishes[targetIndex].getName();
        for (int i = targetIndex; i < dishCount - 1; i++) {
            dishes[i] = dishes[i + 1];
        }
        dishes[dishCount - 1] = null;
        dishCount--;
        System.out.println("המנה '" + removedName + "' הוסרה בהצלחה מהתפריט.");
    }

    public void printRestaurantDishes(User user) {
        Restaurant restaurant = findRestaurantByOwner(user);
        if (restaurant == null) {
            System.out.println("שגיאה: לא נמצאה מסעדה המשויכת לחשבון זה.");
            return;
        }
        System.out.println();
        System.out.println("========================================");
        System.out.println("   תפריט המנות של מסעדת: " + restaurant.getName());
        System.out.println("========================================");
        boolean foundAny = false;
        for (int i = 0; i < dishCount; i++) {
            if (dishes[i] != null && dishes[i].getRestaurant() == restaurant) {
                System.out.println(dishes[i].toString());
                System.out.println("----------------------------------------");
                foundAny = true;
            }
        }
        if (!foundAny) {
            System.out.println("לא נמצאו מנות במסעדה שלך עדיין.");
        }
    }

    public void updateDishAvailability(User user) {
        Restaurant restaurant = findRestaurantByOwner(user);
        if (restaurant == null) {
            System.out.println("שגיאה: לא נמצאה מסעדה המשויכת לחשבון זה.");
            return;
        }
        Dish[] ownerDishes = new Dish[20];
        int ownerDishCount = 0;
        for (int i = 0; i < dishCount; i++) {
            if (dishes[i] != null && dishes[i].getRestaurant() == restaurant) {
                ownerDishes[ownerDishCount] = dishes[i];
                ownerDishCount++;
            }
        }
        if (ownerDishCount == 0) {
            System.out.println("לא הוספת מנות למסעדה שלך עדיין.");
            return;
        }
        System.out.println();
        System.out.println("--- עדכון זמינות מנה במסעדת: " + restaurant.getName() + " ---");
        for (int i = 0; i < ownerDishCount; i++) {
            String status = ownerDishes[i].isAvailable() ? "Available (זמין)" : "Not Available (לא זמין)";
            System.out.println((i + 1) + ". " + ownerDishes[i].getName() + " | סטטוס נוכחי: " + status);
        }
        int choice = -1;
        while (true) {
            System.out.print("בחר את מספר המנה לשינוי הסטטוס (1-" + ownerDishCount + ", או 0 לביטול): ");
            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
                if (choice == 0) {
                    System.out.println("פעולת עדכון הזמינות בוטלה.");
                    return;
                } else if (choice >= 1 && choice <= ownerDishCount) {
                    break;
                } else {
                    System.out.println("מספר מחוץ לטווח, אנא בחר מספר בין 1 ל-" + ownerDishCount + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("קלט לא תקין, אנא הזן מספר שלם.");
            }
        }
        Dish chosenDish = ownerDishes[choice - 1];
        boolean newStatus = !chosenDish.isAvailable();
        chosenDish.setAvailable(newStatus);
        String newStatusStr = newStatus ? "Available (זמין להזמנה)" : "Not Available (לא זמין להזמנה)";
        System.out.println("סטטוס הזמינות של המנה '" + chosenDish.getName() + "' עודכן בהצלחה ל: " + newStatusStr);
    }

    public void createUser() {
        if (userCount >= users.length) {
            System.out.println("שגיאה: הגעת לקיבולת המקסימלית של משתמשים במערכת.");
            return;
        }
        System.out.println();
        System.out.println("--- הרשמת משתמש חדש למערכת ---");
        String username = "";
        while (true) {
            System.out.print("הזן שם משתמש ייחודי: ");
            username = scanner.nextLine().trim();
            if (username.isEmpty()) {
                System.out.println("שם המשתמש אינו יכול להיות ריק.");
                continue;
            }
            boolean exists = false;
            for (int i = 0; i < userCount; i++) {
                if (users[i] != null && users[i].getUsername().equalsIgnoreCase(username)) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                System.out.println("שם משתמש זה כבר תפוס במערכת, אנא בחר שם אחר.");
            } else {
                break;
            }
        }
        String password = "";
        while (true) {
            System.out.print("הזן סיסמה (חייבת לכלול לפחות ספרה אחת ותו מיוחד מתוך $, %, _): ");
            password = scanner.nextLine().trim();
            boolean hasDigit = false;
            boolean hasSpecial = false;
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (Character.isDigit(c)) {
                    hasDigit = true;
                } else if (c == '$' || c == '%' || c == '_') {
                    hasSpecial = true;
                }
            }
            if (hasDigit && hasSpecial) {
                break;
            } else {
                System.out.println("סיסמה חלשה! עליך לכלול לפחות ספרה אחת ותו מיוחד מתוך $, %, _.");
            }
        }
        String phone = "";
        while (true) {
            System.out.print("הזן מספר טלפון (10 ספרות, מתחיל ב-05): ");
            phone = scanner.nextLine().trim();
            boolean allDigits = true;
            for (int i = 0; i < phone.length(); i++) {
                if (!Character.isDigit(phone.charAt(i))) {
                    allDigits = false;
                    break;
                }
            }
            if (phone.length() == 10 && phone.startsWith("05") && allDigits) {
                break;
            } else {
                System.out.println("מספר טלפון לא תקין! חייב להיות בדיוק 10 ספרות ולהתחיל ב-05.");
            }
        }
        String email = "";
        while (true) {
            System.out.print("הזן כתובת אימייל: ");
            email = scanner.nextLine().trim();
            int atIndex = email.indexOf('@');
            int dotIndex = email.lastIndexOf('.');
            if (atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1) {
                break;
            } else {
                System.out.println("כתובת אימייל לא תקינה! חייבת להכיל @ ולאחריו נקודה.");
            }
        }
        boolean isRestaurantOwner = false;
        while (true) {
            System.out.print("בחר סוג חשבון (1 - בעל מסעדה, 2 - לקוח): ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                isRestaurantOwner = true;
                break;
            } else if (choice.equals("2")) {
                isRestaurantOwner = false;
                break;
            } else {
                System.out.println("בחירה לא תקינה, אנא בחר 1 או 2.");
            }
        }
        boolean isVIP = false;
        if (!isRestaurantOwner) {
            while (true) {
                System.out.print("האם הינך לקוח VIP? (1 - כן, 2 - לא): ");
                String vipChoice = scanner.nextLine().trim();
                if (vipChoice.equals("1")) {
                    isVIP = true;
                    break;
                } else if (vipChoice.equals("2")) {
                    isVIP = false;
                    break;
                } else {
                    System.out.println("בחירה לא תקינה, אנא בחר 1 או 2.");
                }
            }
        }
        User newUser = new User(username, password, phone, email, isRestaurantOwner, isVIP);
        users[userCount] = newUser;
        userCount++;
        System.out.println("המשתמש '" + username + "' נרשם בהצלחה במערכת!");
        if (isRestaurantOwner) {
            if (restaurantCount >= restaurants.length) {
                System.out.println("שגיאה: מערך המסעדות במערכת מלא, לא ניתן להוסיף מסעדה נוספת.");
                return;
            }
            System.out.println();
        System.out.println("--- הגדרת פרטי המסעדה עבור בעל המסעדה: " + username + " ---");
            String resName = "";
            while (true) {
                System.out.print("הזן שם מסעדה: ");
                resName = scanner.nextLine().trim();
                if (!resName.isEmpty()) break;
                System.out.println("שם המסעדה אינו יכול להיות ריק.");
            }
            String cuisineType = "";
            while (true) {
                System.out.print("הזן סוג מטבח (איטלקי, אסייתי, בשרים, חלבי וכו'): ");
                cuisineType = scanner.nextLine().trim();
                if (!cuisineType.isEmpty()) break;
                System.out.println("סוג המטבח אינו יכול להיות ריק.");
            }
            String address = "";
            while (true) {
                System.out.print("הזן כתובת המסעדה: ");
                address = scanner.nextLine().trim();
                if (!address.isEmpty()) break;
                System.out.println("הכתובת אינה יכולה להיות ריקה.");
            }
            String resPhone = "";
            while (true) {
                System.out.print("הזן טלפון של המסעדה: ");
                resPhone = scanner.nextLine().trim();
                if (!resPhone.isEmpty()) break;
                System.out.println("מספר הטלפון אינו יכול להיות ריק.");
            }
            Restaurant newRestaurant = new Restaurant(resName, cuisineType, address, resPhone, newUser);
            restaurants[restaurantCount] = newRestaurant;
            restaurantCount++;
            System.out.println("המסעדה '" + resName + "' נוצרה בהצלחה וקושרה לבעלים: " + username + "!");
        }
    }

    public User login() {
        System.out.println();
        System.out.println("--- התחברות למערכת ---");
        System.out.print("הזן שם משתמש: ");
        String username = scanner.nextLine().trim();
        System.out.print("הזן סיסמה: ");
        String password = scanner.nextLine().trim();
        for (int i = 0; i < userCount; i++) {
            if (users[i] != null && users[i].getUsername().equalsIgnoreCase(username)) {
                if (users[i].checkPassword(password)) {
                    System.out.println("התחברת בהצלחה, ברוך הבא " + users[i].getUsername() + "!");
                    return users[i];
                } else {
                    System.out.println("שגיאה: הסיסמה שהוזנה אינה נכונה.");
                    return null;
                }
            }
        }
        System.out.println("שגיאה: שם המשתמש '" + username + "' אינו קיים במערכת.");
        return null;
    }

    public void printAllDishes() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("   כל המנות הקיימות בכל המסעדות במערכת   ");
        System.out.println("========================================");
        if (dishCount == 0) {
            System.out.println("אין מנות רשומות במערכת עדיין.");
            return;
        }
        for (int i = 0; i < dishCount; i++) {
            if (dishes[i] != null) {
                System.out.println(dishes[i].toString());
                System.out.println("----------------------------------------");
            }
        }
    }

    public User[] getUsers() { return users; }
    public int getUserCount() { return userCount; }
    public Restaurant[] getRestaurants() { return restaurants; }
    public int getRestaurantCount() { return restaurantCount; }
    public Dish[] getDishes() { return dishes; }
    public int getDishCount() { return dishCount; }
    public Order[] getOrders() { return orders; }
    public int getOrderCount() { return orderCount; }
}
