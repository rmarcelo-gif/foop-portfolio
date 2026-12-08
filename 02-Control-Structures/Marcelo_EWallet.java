import java.util.Scanner;

public class Marcelo_EWallet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = input.nextDouble();
        int choice = 0;
        
        while (choice != 4) {
            choice = input.nextInt();
            
            switch (choice) {
                case 1:
                    double cashin = input.nextDouble();
                        balance += cashin;
                        System.out.printf("Cash In: P%.2f | Balance: P%.2f\n", cashin, balance);
                        break;
                case 2:
                    double pay = input.nextDouble();
                    if (balance >= pay) {
                        balance -= pay;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f\n", pay, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                    
                case 3:
                    System.out.printf("Balance: P%.2f\n", balance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    System.out.printf("Final Balance: P%.2f\n", balance);
                    break;
                    
                default:
                    System.out.println("Invalid choice.");
                    
            }       
        }
    }
}
