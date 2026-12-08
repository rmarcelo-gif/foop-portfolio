import java.util.Scanner;

public class Marcelo_ReportCard {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        int grade1 = input.nextInt();
        int grade2 = input.nextInt();
        int grade3 = input.nextInt();
        int grade4 = input.nextInt();
        
        double average = (grade1 + grade2 + grade3 + grade4) / 4.0;
        
        String descriptor;
        if (average >= 90) {
            descriptor = "Outstanding";
        } else if (average >= 85) {
            descriptor = "Very Satisfactory";
        } else if (average >= 80) {
            descriptor = "Satisfactory";
        } else if (average >= 75) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did not Meet Expectations";
        }
        
        String remarks;
        if (average >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        String honor;
        if (average >= 98) {
            honor = "With Highest Honors";
        } else if (average >= 95) {
            honor = "With High Honors";
        } else if (average >= 90){
            honor = "With Honors";
        } else {
            honor = "None";
        }
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Descriptor: " + descriptor);
        System.out.println("Remarks: " + remarks);
        System.out.println("Honor: " + honor);
    }
}
