import java.util.Scanner;

public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name[] = new String[3];
        int age[] = new int[3];
        int rollNo[] = new int[3];
        int marks[][] = new int[3][3];

        float avg, per;

        // Input
        for (int i = 0; i < 3; i++) {
            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Name: ");
            name[i] = sc.next();

            System.out.print("Age: ");
            age[i] = sc.nextInt();

            System.out.print("Roll No: ");
            rollNo[i] = sc.nextInt();

            System.out.println("Enter marks of 3 subjects:");
            for (int j = 0; j < 3; j++) {
                marks[i][j] = sc.nextInt();
            }
        }

        // Output
        System.out.println("\n----- STUDENT DETAILS -----");

        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += marks[i][j];
            }

            avg = sum / 3.0f;
            per = (sum / 300.0f) * 100;

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Name      : " + name[i]);
            System.out.println("Age       : " + age[i]);
            System.out.println("Roll No   : " + rollNo[i]);
            System.out.println("Marks     : " +
                    marks[i][0] + " " +
                    marks[i][1] + " " +
                    marks[i][2]);
            System.out.println("Average   : " + avg);
            System.out.println("Percentage: " + per + "%");
        }

        sc.close();
    }
}
