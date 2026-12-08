import java.util.Scanner;

public class Marcelo_Condo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int firstfloor = input.nextInt();
        int lastfloor= input.nextInt();
        int unitsperfloor = input.nextInt();
        
        int totalunits = 0;
        for (int floor = firstfloor; floor <= lastfloor; floor++) {
            if (floor == 13) {
                continue;
            }
            System.out.print("Floor " + floor + ":");
            for (int unit = 1; unit <= unitsperfloor; unit++) {
                System.out.print(" " + (floor * 100 + unit));
                totalunits++;
                
            }
            System.out.println();
        }
        System.out.println("Total Units: " + totalunits);
    }
}
