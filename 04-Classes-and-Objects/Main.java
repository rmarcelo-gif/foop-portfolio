import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String itemName = sc.nextLine();
        double price = sc.nextDouble();
        int stock = sc.nextInt();
        double newprice = sc.nextDouble();
        
        CoopItem item = new CoopItem(itemName, price, stock);
        
        item.showInfo();
        
        item.setPrice(newprice);
        System.out.println("After price update: ");
        
        item.showInfo();
    }
}
