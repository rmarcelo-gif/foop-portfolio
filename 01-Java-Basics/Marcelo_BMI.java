import java.util.Scanner;

public class Marcelo_BMI{
    public static void main(String[] args){
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weight = input.nextDouble();
        double height = input.nextDouble();
        
        height = height / 100;
        double BMI = weight / (height * height);
        
        boolean normal  = BMI >= LOWEST_NORMAL && BMI < OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", height);
        System.out.printf("BMI: %.2f%n", BMI);
        System.out.printf("Normal BMI: %b%n", normal);
    }
}
