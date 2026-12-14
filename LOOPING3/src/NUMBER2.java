import javax.swing.JOptionPane;

public class NUMBER2 {
    public static void main(String[] args) {
        String result = "";

        for(int i = 2; i <= 100; i += 2){
            result += i + " ";

            if(i % 20 == 0){
                result += "\n";
            }
        }

        JOptionPane.showMessageDialog(null, result);
    }
}