import java.util.Scanner;

public class AcademicScoreTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Academic Score Tracker");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Tamil Mark: ");
        int tamil = sc.nextInt();
        System.out.print("Enter English Mark: ");
        int english = sc.nextInt();
        System.out.print("Enter Maths Mark: ");
        int maths = sc.nextInt();
        int total = tamil + english + maths;
        double average = total / 3.0;

        System.out.println("\nStudent Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        if (average >= 50) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
        sc.close();
    }
}
