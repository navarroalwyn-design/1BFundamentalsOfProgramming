public class ACT1COFFEESHOPSALESTRACKER {
    public static void main(String[] args) {

        // ========== PART 1: SETUP NG ARRAY ==========

        // Gumawa ng integer array na may benta ng kape bawat araw (7 araw)
        int[] weeklySales = {120, 145, 130, 155, 180, 210, 195};

        // Pangalan ng mga araw na katapat ng bawat benta
        String[] daysOfWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        // ========== PART 2: IPAKITA ANG DATA ==========

        System.out.println("===== DAILY SALES =====");
        // Ulitin para sa bawat araw gamit ang for loop
        for (int i = 0; i < weeklySales.length; i++) {
            // Ipakita ang pangalan ng araw at kung ilang tasa ang nabenta
            System.out.println(daysOfWeek[i] + " sales: " + weeklySales[i] + " cups");
        }

        // ========== PART 3: KABUUAN AT KARANIWAN ==========

        // Simulan ang kabuuang benta sa 0
        int totalSales = 0;
        // I-add ang lahat ng benta gamit ang enhanced for-each loop
        for (int dailySale : weeklySales) {
            totalSales += dailySale;
        }

        // Kunin ang karaniwang benta — ginawang double para hindi mawala ang decimal
        double averageSales = (double) totalSales / weeklySales.length;

        System.out.println("\n===== WEEKLY SUMMARY =====");
        System.out.println("Total Sales: " + totalSales + " cups");
        System.out.printf("Average Daily Sales: %.2f cups%n", averageSales);

        // ========== PART 4: PINAKAMATAAS AT PINAKAMABABANG BENTA ==========

        // Simulan ang pinakamataas at pinakamababang benta gamit ang unang araw
        int maxSales = weeklySales[0];
        int minSales = weeklySales[0];
        String bestDay = daysOfWeek[0];
        String worstDay = daysOfWeek[0];

        // Simulan sa index 1 kasi nakuha na natin ang index 0
        for (int i = 1; i < weeklySales.length; i++) {
            // Kung mas malaki ang kasalukuyang benta → ito na ang pinakamataas
            if (weeklySales[i] > maxSales) {
                maxSales = weeklySales[i];
                bestDay = daysOfWeek[i];
            }
            // Kung mas maliit ang kasalukuyang benta → ito na ang pinakamababa
            if (weeklySales[i] < minSales) {
                minSales = weeklySales[i];
                worstDay = daysOfWeek[i];
            }
        }

        System.out.println("\n===== BEST & WORST DAYS =====");
        System.out.println("Best day was " + bestDay + " with " + maxSales + " cups sold.");
        System.out.println("Slowest day was " + worstDay + " with " + minSales + " cups sold.");
    }
}