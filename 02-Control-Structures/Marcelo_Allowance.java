import java.util.Scanner;

public class Marcelo_Allowance{
    public static void main(String[] args){
        final int schooldays = 5;
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weekly = input.nextDouble();
        double daily = weekly / schooldays;
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
        
    }
}
