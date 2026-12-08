import java.util.Scanner;

public class Marcelo_LibraryFine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String name = scanner.nextLine();
        char type = scanner.next().charAt(0);
        int daysoverdue = scanner.nextInt();
        
        double rateperday;
        if (type == 'R') {
            rateperday = 20.00;
        } else if (type == 'F') {
            rateperday = 10.00;
        } else {
            rateperday = 5.00;
        }
        
        double fine = daysoverdue * rateperday;
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + daysoverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100.00) {
            System.out.println("Borrowing: Suspended");
        } else {
            System.out.println("Borrowing: Allowed");
        }
    }
}
