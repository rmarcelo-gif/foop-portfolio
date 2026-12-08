import java.util.Scanner;

public class Marcelo_TuronSales {
    public static void main(String[] args) {
        final double price = 15.00;
        final int soldout = 120;
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        int totalpieces = 0;
        int soldoutdays = 0;
        for (int day = 1; day <= days; day++) {
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalpieces += pieces;
            if (pieces >= soldout) {
                soldoutdays++;
            }
        }
        double sales = totalpieces * price;
        double average = (double) totalpieces / days;
        System.out.println("Total Pieces: " + totalpieces);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldoutdays);
    }
}
