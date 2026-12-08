import java.util.Scanner;

public class Marcelo_Discount{
    public static void main(String [] args){
        final double minimumfare = 13;
        final double discount = 0.20;
        Scanner input = new Scanner(System.in);
        char type = input.next(). charAt(0);
        double fare;
        if (type == 'S'){
            System.out.println("Passenger: Student");
            fare = minimumfare - minimumfare * discount;
        } else if (type == 'C'){
            System.out.println("Passenger: Senior Citizen");
            fare = minimumfare - minimumfare * discount;
        } else if (type == 'P'){
            System.out.println("Passenger: PWD");
            fare = minimumfare - minimumfare * discount;
        } else {
            System.out.println("Passenger: Regular");
            fare = minimumfare;
        }
        System.out.printf("Fare: P%.2f%n", fare);
    }
}
