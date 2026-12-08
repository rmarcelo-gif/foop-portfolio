import java.util.Scanner;

public class Marcelo_MealOrder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int mealnumber = scanner.nextInt();
        int quantity = scanner.nextInt();
        
        String meal = "";
        double price = 0.0;
        
        switch (mealnumber) {
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
        }
        
        if (mealnumber < 1 || mealnumber > 4) {
            System.out.println("Invalid Meal Number.");
        } else {
            double total = price * quantity;
            System.out.println("Meal: " + meal);
            System.out.printf("Price: P%.2f%n", price);
            System.out.println("Quantity: " + quantity);
            System.out.printf("Total: P%.2f%n", total);
        }
    }
}
