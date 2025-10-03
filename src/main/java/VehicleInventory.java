import java.util.Scanner;

public class VehicleInventory {
    // Capacity up to 20 vehicles
    private static final int MAX = 20;
    private static Vehicle[] inventory = new Vehicle[MAX];
    private static int count = 0; // how many are currently stored

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Preload 6 vehicles
        preload();

        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println(" 1 - List all vehicles");
            System.out.println(" 2 - Search by make/model");
            System.out.println(" 3 - Search by price range");
            System.out.println(" 4 - Search by color");
            System.out.println(" 5 - Add a vehicle");
            System.out.println(" 6 - Quit");
            System.out.print("Enter your command: ");

            int command = readInt(sc);

            switch (command) {
                case 1 -> listAllVehicles();
                case 2 -> findVehiclesByMakeModel(sc);
                case 3 -> findVehiclesByPrice(sc);
                case 4 -> findVehiclesByColor(sc);
                case 5 -> addVehicle(sc);
                case 6 -> { System.out.println("Goodbye!"); sc.close(); return; }
                default -> System.out.println("Please choose 1-6.");
            }
        }
    }

    private static void preload() {
        addPreloaded(new Vehicle(101121, "Ford Explorer",     "Red",    45000, 13500.00f));
        addPreloaded(new Vehicle(101122, "Toyota Camry",      "Blue",   60000, 11000.00f));
        addPreloaded(new Vehicle(101123, "Chevrolet Malibu",  "Black",  50000,  9700.00f));
        addPreloaded(new Vehicle(101124, "Honda Civic",       "White",  70000,  7500.00f));
        addPreloaded(new Vehicle(101125, "Subaru Outback",    "Green",  55000, 14500.00f));
        addPreloaded(new Vehicle(101126, "Jeep Wrangler",     "Yellow", 30000, 16000.00f));
    }

    private static void addPreloaded(Vehicle v) {
        if (count < MAX) {
            inventory[count++] = v;
        }
    }

    // ----- Menu actions -----

    private static void listAllVehicles() {
        if (count == 0) {
            System.out.println("No vehicles in inventory.");
            return;
        }
        System.out.println("\n--- Vehicle List (" + count + ") ---");
        for (int i = 0; i < count; i++) {
            System.out.println(inventory[i]);
        }
    }

    private static void findVehiclesByMakeModel(Scanner sc) {
        System.out.print("Enter make/model text to search (e.g., 'Ford' or 'Camry'): ");
        String term = readLine(sc).toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (inventory[i].getMakeModel().toLowerCase().contains(term)) {
                if (!found) System.out.println("\nMatches:");
                System.out.println(inventory[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No matches for: " + term);
    }

    private static void findVehiclesByPrice(Scanner sc) {
        System.out.print("Enter minimum price: ");
        float min = readFloat(sc);
        System.out.print("Enter maximum price: ");
        float max = readFloat(sc);
        if (min > max) {
            System.out.println("Swapping min/max so min <= max.");
            float tmp = min; min = max; max = tmp;
        }

        boolean found = false;
        for (int i = 0; i < count; i++) {
            float p = inventory[i].getPrice();
            if (p >= min && p <= max) {
                if (!found) System.out.println("\nMatches:");
                System.out.println(inventory[i]);
                found = true;
            }
        }
        if (!found) System.out.printf("No vehicles in price range $%.2f - $%.2f%n", min, max);
    }

    private static void findVehiclesByColor(Scanner sc) {
        System.out.print("Enter color to search (e.g., 'Red'): ");
        String color = readLine(sc).trim();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (inventory[i].getColor().equalsIgnoreCase(color)) {
                if (!found) System.out.println("\nMatches:");
                System.out.println(inventory[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No matches for color: " + color);
    }

    private static void addVehicle(Scanner sc) {
        if (count >= MAX) {
            System.out.println("Inventory is full (max " + MAX + ").");
            return;
        }

        System.out.println("\nEnter vehicle details:");
        System.out.print("Vehicle ID (long): ");
        long id = readLong(sc);

        System.out.print("Make/Model: ");
        String makeModel = readLine(sc);

        System.out.print("Color: ");
        String color = readLine(sc);

        System.out.print("Odometer (int): ");
        int odo = readInt(sc);

        System.out.print("Price (float): ");
        float price = readFloat(sc);

        inventory[count++] = new Vehicle(id, makeModel, color, odo, price);
        System.out.println("Vehicle added!");
    }

    // ----- Simple input helpers (beginner-friendly) -----

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            sc.next(); // discard
        }
        int v = sc.nextInt();
        sc.nextLine(); // consume leftover newline
        return v;
    }

    private static long readLong(Scanner sc) {
        while (!sc.hasNextLong()) {
            System.out.print("Please enter a whole number: ");
            sc.next();
        }
        long v = sc.nextLong();
        sc.nextLine();
        return v;
    }

    private static float readFloat(Scanner sc) {
        while (!sc.hasNextFloat()) {
            System.out.print("Please enter a number (e.g., 12345.67): ");
            sc.next();
        }
        float v = sc.nextFloat();
        sc.nextLine();
        return v;
    }

    private static String readLine(Scanner sc) {
        String line = sc.nextLine();
        while (line.trim().isEmpty()) {
            System.out.print("(empty) Please type something: ");
            line = sc.nextLine();
        }
        return line;
    }
}

