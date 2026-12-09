
    import java.util.Scanner;

    public class RentalApp {
    private static Equipment[] items = new Equipment[5];
    private static boolean[] rented = new boolean[5];
    private static Scanner sc = new Scanner(System.in);

    private static void loadSampleData() {
        items[0] = new Camera("E01", "Canon DSLR", 500);
        items[1] = new PowerTool("E02", "Bosch Drill", 250);
        items[2] = new Camera("E03", "Sony Mirrorless", 650);
        items[3] = new PowerTool("E04", "Circular Saw", 300);
        items[4] = new PowerTool("E05", "Angle Grinder", 200);
    }
    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Equipment findById(String id) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].getId().equalsIgnoreCase(id)) {
                return items[i];
            }
        }
        return null;
    }
    private static boolean isAvailable(Equipment item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == item) {
                return !rented[i];
            }
        }
        return false;
    }
    private static void viewEquipment() {
        System.out.printf("%-6s %-16s %-8s %-13s %s%n",
                "ID", "Name", "Type", "Rate", "Status");
        System.out.println("-------------------------------------------------------");
     
        for (Equipment e : items) {
                boolean available = e instanceof Rentable && isAvailable(e);
                System.out.printf("%-6s %-16s %-8s %-13.2f %s%n",
                    e.getId(), e.getName(), e.getClass().getSimpleName(),
                    e.getDailyRate(), available ? "Available" : "Rented");
        }
    }
    private static void rentEquipment() {
        System.out.print("Enter equipment ID: ");
        String id = sc.nextLine().trim();

        Equipment item = findById(id);
        if (item == null) {
            System.out.println("Unknown equipment ID: " + id);
            return;
        }
        if (!(item instanceof Rentable)) {
            System.out.println("This equipment cannot be rented.");
            return;
        }
        if (!isAvailable(item)) {
            System.out.println(item.getId() + " is already rented.");
            return;
        }

        Integer days = readInt("Number of days: ");
        if (days == null) {
            System.out.println("Please enter a valid number.");
            return;
        }
        if (days < 1) {
            System.out.println("Days must be at least 1.");
            return;
        }

        Rentable r = (Rentable) item;
        r.rent(days);
        for (int i = 0; i < items.length; i++) {
            if (items[i] == item) {
                rented[i] = true;
                break;
            }
        }

        double extra = item.getExtraCharge();
        double total = item.calculateFee(days);

        System.out.println();
        System.out.println("========== RENTAL SUMMARY ==========");
        System.out.printf("Item:          %s (%s)%n", item.getName(), item.getId());
        System.out.printf("Days:          %d%n", days);
        System.out.printf("Daily rate:    PHP %,.2f%n", item.getDailyRate());
        System.out.printf("Extra charge:  PHP %,.2f%n", extra);
        System.out.printf("TOTAL:         PHP %,.2f%n", total);
        System.out.println("====================================");
        System.out.println(item.getId() + " is now Rented.");
    }
    public static void main(String[] args) {
        loadSampleData();

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("[1] View equipment  [2] Rent equipment  [0] Exit");
            Integer input = readInt("Choose: ");

            if (input == null) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            choice = input;

            switch (choice) {
                case 1:
                    viewEquipment();
                    break;
                case 2:
                    rentEquipment();
                    break;
                case 0:
                    System.out.println("Thank you. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu number. Try 1, 2 or 0.");
            }
        }
        sc.close();
    }
}
