import java.util.Scanner;

public class Marcelo_Samal{
    public static void main(String[] args){
        final double boat = 30.00;
        final double entrance = 150.00;
        final double cottage = 1500.00;
        
        Scanner sc = new Scanner(System.in);
        
        String leader = sc.nextLine();
        int person = sc.nextInt();
        int traveltime = sc.nextInt();
        double budget = sc.nextDouble();
        
        double boattotal = boat * 2 * person;
        double entrancetotal = entrance * person;
        double cottagetotal = cottage;
        double totalcost = boattotal + entrancetotal + cottagetotal;
        double costperperson = totalcost / person;
        int hours = traveltime / 60;
        int minutes = traveltime % 60;
        
        boolean withinbudget = costperperson <= budget;
        
        System.out.println("Output:");
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + leader);
        System.out.println("Group Size: " + person);
        System.out.printf("%-14s%12s\n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f\n", "Boat Fare", boattotal);
        System.out.printf("%-14s%12.2f\n", "Entrance Fee", entrancetotal);
        System.out.printf("%-14s%12.2f\n", "Cottage", cottagetotal);
        System.out.printf("%-14s%12.2f\n", "Total", totalcost);
        System.out.printf("%-14s%12.2f\n", "Per Person", costperperson);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.println("Within Budget: " + withinbudget);
    }
}
