package moon_circle;

import java.io.File;
import java.util.List;

/** Demo of the Moon Circle object-oriented database. Run this class. */
public class Main {

    public static void main(String[] args) {

        // Start from a clean database every run
        new File("moon_circle.odb").delete();
        new File("moon_circle.odb$").delete();

        // ---------- CREATE ----------
        System.out.println("=== 1. CREATE ===");
        DB.addGame(new Game("Moon Night", "ليلة قمر", 280, 3, 8, 15, 50));
        DB.addGame(new Game("The Circle", "الدايرة", 240, 2, 10, 8, 60));
        DB.addGame(new Game("Star Race", "سباق النجوم", 220, 2, 5, 8, 40));
        DB.addGame(new Game("Moon Circle Bundle", "باقة Moon Circle", 600, 2, 10, 8, 20));

        DB.addCustomer(new Customer("Ahmed Ali", "ahmed@mail.com", "Cairo"));
        DB.addCustomer(new Customer("Sara Hassan", "sara@mail.com", "Sharqia"));
        DB.addCustomer(new Customer("Omar Khaled", "omar@mail.com", "Cairo"));

        DB.addOrder(1, 1, 2);   // Ahmed buys 2 x Moon Night
        DB.addOrder(1, 4, 1);   // Ahmed buys 1 x Bundle
        DB.addOrder(2, 2, 1);   // Sara buys 1 x The Circle
        DB.addOrder(3, 3, 3);   // Omar buys 3 x Star Race

        printGames("All games:", DB.getAllGames());

        // ---------- RETRIEVE ----------
        System.out.println("\n=== 2. RETRIEVE ===");
        System.out.println(DB.getGameById(1));
        System.out.println(DB.getCustomerById(2));
        System.out.println(DB.getOrderById(1));

        // ---------- UPDATE ----------
        System.out.println("\n=== 3. UPDATE ===");
        DB.updateGame(2, 250.0, null);                       // new price for The Circle
        DB.updateCustomer(2, null, "sara.new@mail.com", null);
        DB.updateOrderQuantity(1, 3);                        // Ahmed: 3 x Moon Night
        System.out.println(DB.getGameById(2));
        System.out.println(DB.getCustomerById(2));
        System.out.println(DB.getOrderById(1));

        // ---------- QUERIES ----------
        System.out.println("\n=== 4. QUERIES ===");
        printGames("Games cheaper than 260 LE:", DB.getGamesCheaperThan(260));

        System.out.println("\nOrders of customer 1 (Ahmed):");
        for (GameOrder o : DB.getOrdersOfCustomer(1)) System.out.println("  " + o);

        System.out.println("\nCustomers in Cairo:");
        for (Customer c : DB.getCustomersByCity("Cairo")) System.out.println("  " + c);

        System.out.println("\nNumber of customers : " + DB.countCustomers());
        System.out.println("Total revenue       : " + DB.totalRevenue() + " LE");
        System.out.println("Average game price  : " + DB.averageGamePrice() + " LE");
        System.out.println("Highest game price  : " + DB.maxGamePrice() + " LE");

        // ---------- DELETE ----------
        System.out.println("\n=== 5. DELETE ===");
        DB.deleteOrder(4);
        DB.deleteCustomer(3);
        DB.deleteGame(99);   // does not exist -> error message

        System.out.println("\nNumber of customers after delete: " + DB.countCustomers());
        System.out.println("Total revenue after delete      : " + DB.totalRevenue() + " LE");
    }

    private static void printGames(String title, List<Game> games) {
        System.out.println(title);
        for (Game g : games) System.out.println("  " + g);
    }
}
