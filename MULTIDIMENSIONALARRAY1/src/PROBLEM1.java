// I-import ang Arrays class mula sa java.util package para magamit ang deepToString method
import java.util.Arrays;public class PROBLEM1 {
    public static void main(String[] args) {

        // 1️Gumawa at maglagay ng laman sa 2D String array na tinatawag na "seats"
        // May 2 hilera (rows) at 3 upuan (columns) bawat hilera
        String[][] seats = {
                {"Alice", "Bob", "Charlie"},   // Unang hilera (index 0)
                {"David", "Emma", "Frank"}     // Ikalawang hilera (index 1)
        };

        // 2️Ipakita ang pangalan ng nasa ikalawang hilera, ikatlong upuan
        // Ang index ay nagsisimula sa 0, kaya Row 2 = index 1, Column 3 = index 2
        System.out.println("Second row, third seat: " + seats[1][2]);

        // 3️Palitan ang "Bob" ng "Vacant"
        // Si Bob ay nasa Row 1 = index 0, Column 2 = index 1
        seats[0][1] = "Vacant";

        // 4️Gamitin ang Arrays.deepToString para ipakita ang buong ayos ng upuan
        System.out.println("Complete seating arrangement: " + Arrays.deepToString(seats));
    }
}