import java.util.Scanner;

public class Marcelo_Grade{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Written Work ");
        double writtenwork = input.nextDouble();
        // System.out.print("Performance Task ");
        double performancetask = input.nextDouble();
        
        double average = writtenwork * 0.20;
        double avg = performancetask * 0.50;
        double beforeexam = writtenwork * 0.20 + performancetask * 0.50;
        double esn = (75 - beforeexam) / .30;
        double hpg = beforeexam + (100 * .30);
        
        System.out.printf("Name: %s%n", name );
        System.out.printf("Written Work: %.2f%n", writtenwork);
        System.out.printf("Performance Task: %.2f%n", performancetask);
        System.out.printf("Grade Before Exam: %.2f%n", beforeexam);
        System.out.printf("Exam Score Needed: %.2f%n", esn);
        System.out.printf("Highest Possible Grade: %.2f%n", hpg);
    }
}
