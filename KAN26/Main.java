package KAN26;

import java.util.Scanner;

public class Main {
    private static RestaurantSystem system = new RestaurantSystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   מערכת הזמנות ממסעדות                           ");
        System.out.println("==================================================");
        while (true) {
            showMainMenu();
        }
    }

    private static void showMainMenu() {
        System.out.println();
        System.out.println("--- תפריט ראשי ---");
        System.out.println("1 — הרשמת משתמש חדש");
        System.out.println("2 — התחברות למערכת");
        System.out.println("3 — הצגת כל המנות במערכת");
        System.out.println("4 — יציאה מהמערכת");
        System.out.print("בחר אפשרות (1-4): ");
        if (!scanner.hasNextLine()) {
            System.exit(0);
        }
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                system.createUser();
                break;
            case "2":
                User loggedInUser = system.login();
                if (loggedInUser != null) {
                    if (loggedInUser.isRestaurantOwner()) {
                        ownerMenu(system, loggedInUser);
                    } else {
                        System.out.println("התחברת כלקוח: " + loggedInUser.getUsername());
                        System.out.println("פרטי החשבון שלך: " + loggedInUser.toString());
                    }
                }
                break;
            case "3":
                system.printAllDishes();
                break;
            case "4":
                System.out.println("להתראות!");
                System.exit(0);
                break;
            default:
                System.out.println("אפשרות לא תקינה, אנא נסה שוב.");
        }
    }

    private static void ownerMenu(RestaurantSystem system, User user) {
        while (true) {
            System.out.println();
        System.out.println("========================================");
            System.out.println("   תפריט ניהול מסעדה — שלום, " + user.getUsername());
            System.out.println("========================================");
            System.out.println("1. הוספת מנה חדשה לתפריט");
            System.out.println("2. הסרת מנה מהתפריט");
            System.out.println("3. עדכון זמינות מנה בתפריט");
            System.out.println("4. הצגת המנות שלי");
            System.out.println("5. הצגת כל המנות במערכת");
            System.out.println("6. התנתקות וחזרה לתפריט הראשי");
            System.out.print("בחר פעולה (1-6): ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    system.addNewDish(user);
                    break;
                case "2":
                    system.removeDish(user);
                    break;
                case "3":
                    system.updateDishAvailability(user);
                    break;
                case "4":
                    system.printRestaurantDishes(user);
                    break;
                case "5":
                    system.printAllDishes();
                    break;
                case "6":
                    System.out.println("מתנתק וחוזר לתפריט הראשי...");
                    return;
                default:
                    System.out.println("אפשרות לא תקינה, אנא בחר מספר בין 1 ל-6.");
            }
        }
    }
}
