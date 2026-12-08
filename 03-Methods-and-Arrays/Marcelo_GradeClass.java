import java.util.Scanner;

public class Marcelo_GradeClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int inGrades = sc.nextInt();
        
        int passcount = 0;
        int failcount = 0;
        
        for (int i = 1; i <= inGrades; i++){
            System.out.print("Enter Grade " + i + ": ");
            int grade = sc.nextInt();
            
            if (grade >= 75) {
                passcount++;
            } else {
                failcount++;
            }
        }
            System.out.println("\nResults:");
    System.out.println("Pass: " + passcount);
    System.out.println("Fail: " + failcount);
    
    sc.close();
    }
}
