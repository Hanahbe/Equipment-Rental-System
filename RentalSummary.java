public class RentalSummary {

    public static void generateSummary(Equipment item, int days) {

        double dailyRate = item.getDailyRate();
        double extraCharge = item.getExtraCharge();
        double total = item.calculateFee(days);

        System.out.println("\n===== RENTAL SUMMARY =====");

        System.out.println("Equipment ID: " + item.getId());
        System.out.println("Equipment Name: " + item.getName());
        System.out.println("Number of Days: " + days);

        System.out.printf("Daily Rate: ₱%.2f%n", dailyRate);
        System.out.printf("Extra Charge: ₱%.2f%n", extraCharge);
        System.out.printf("Total Fee: ₱%.2f%n", total);

        System.out.println("==========================");
    }
}