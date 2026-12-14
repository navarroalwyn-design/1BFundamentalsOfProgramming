import javax.swing.JOptionPane;

public class NUMBER3 {
    public static void main(String[] args) {
        double balance = 20000.00;

        JOptionPane.showMessageDialog(null, "Initial Balance: P" + balance);
        JOptionPane.showMessageDialog(null,
                "Enter positive = Deposit\nEnter negative = Withdraw\nEnter 0 = STOP");

        while(true){
            String inputStr = JOptionPane.showInputDialog("Enter amount:");
            double amount = Double.parseDouble(inputStr);

            if(amount == 0){
                JOptionPane.showMessageDialog(null, "Final Balance: P" + balance);
                break;
            }
            else if(amount > 0){
                balance += amount;
                JOptionPane.showMessageDialog(null, "Deposited: P" + amount
                        + "\nNew Balance: P" + balance);
            }
            else{
                double withdrawAmount = -amount;
                if(withdrawAmount > balance){
                    JOptionPane.showMessageDialog(null, "INSUFFICIENT FUNDS!",
                            "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    balance -= withdrawAmount;
                    JOptionPane.showMessageDialog(null, "Withdrew: P" + withdrawAmount
                            + "\nNew Balance: P" + balance);
                }
            }
        }
    }
}