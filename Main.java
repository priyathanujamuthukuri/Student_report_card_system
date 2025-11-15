import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of students: ");
            int n = sc.nextInt();
            Student[] students = new Student[n];

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details for Student " + (i + 1));
                sc.nextLine(); // consume newline
                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Roll No: ");
                int rollNo = sc.nextInt();

                int[] marks = new int[3];
                for (int j = 0; j < 3; j++) {
                    System.out.print("Enter marks for Subject " + (j + 1) + ": ");
                    marks[j] = sc.nextInt();
                    if (marks[j] < 0 || marks[j] > 100) {
                        throw new IllegalArgumentException("Marks must be between 0 and 100");
                    }
                }

                students[i] = new Student(name, rollNo, marks);
            }

            System.out.println("\n=== Student Report Cards ===");
            for (Student s : students) {
                s.displayReport();
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}