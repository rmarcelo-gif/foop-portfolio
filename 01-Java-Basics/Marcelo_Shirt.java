import java.util.Scanner;

public class Marcelo_Shirt{
    public static void main(String[] args){
        final int PACK_SIZE = 5;
        final double PRICE = 285.00;
        
        Scanner sc = new Scanner(System.in);
        int numShirts = sc.nextInt();
        
        sc.nextLine();
        
        String buyer = sc.nextLine();
        String sizeInput = sc.nextLine();
        double amountpaid = sc.nextDouble();
        
        char sizeChar = sizeInput.toUpperCase().charAt(0);
        String size = String.valueOf(sizeChar);
        double pack = 0;
        double looseprice = 0;
        
        int packs = numShirts / PACK_SIZE;
        int looseshirts = numShirts % PACK_SIZE;
        
        double totalcost = numShirts * PRICE;
        double balance  = totalcost - amountpaid;
        int percentpaid = (int) ((amountpaid / totalcost) * 100);
        boolean fullyPaid  = amountpaid >= totalcost;
        
        System.out.printf("Buyer: %s%n", buyer);
        System.out.printf("Size: %s%n", size);
        System.out.printf("Shirts: %d%n", numShirts);
        System.out.printf("Packs of %d: %d%n", PACK_SIZE, packs);
        System.out.printf("Loose Shirts: %d%n", looseshirts);
        System.out.printf("Total Cost: P%.2f%n", totalcost);
        System.out.printf("Amount Paid: P%.2f%n", amountpaid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percentpaid);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}
