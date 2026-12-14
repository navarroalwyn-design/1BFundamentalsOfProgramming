import java.util.Scanner;
import javax.swing.JOptionPane;

public class NUMBER1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        JOptionPane.showMessageDialog(null, "Enter 10 numbers:");

        for(int i = 1; i <= 10; i++){
            String numStr = JOptionPane.showInputDialog("Enter number " + i + ":");
            int num = Integer.parseInt(numStr);

            if(num > highest){
                highest = num;
            }
            if(num < lowest){
                lowest = num;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Highest number: " + highest + "\nLowest number: " + lowest);

        input.close();
    }
}