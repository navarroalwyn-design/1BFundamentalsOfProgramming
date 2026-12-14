// Gumawa ng klase na tinatawag na TemperatureTracker
public class PROBLEM2 {
    public static void main(String[] args) {

        // 1️ Gumawa ng 1D double array na may laman na 5 elemento
        double[] temperatures = new double[5];

        // 2️ Maglagay ng mga halaga gamit ang tamang index
        temperatures[0] = 32.5;   // Araw 1
        temperatures[1] = 34.0;   // Araw 2
        temperatures[2] = 31.8;   // Araw 3
        temperatures[3] = 33.2;   // Araw 4
        temperatures[4] = 35.1;   // Araw 5

        // 3️ Ipakita ang lahat ng temperatura gamit ang for loop at .length
        System.out.println("=== Listahan ng Temperatura ===");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("Araw " + (i + 1) + ": " + temperatures[i] + "°C");
        }

        // 4️ Baguhin ang temperatura ng ikatlong araw (index 2) mula 31.8 → 32.0
        temperatures[2] = 32.0;

        // 5️ Ipakita ang na-update na temperatura ng ikatlong araw
        System.out.println("\nNa-update na Temperatura ng Araw 3: " + temperatures[2] + "°C");
    }
}