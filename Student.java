import java.util.Arrays;

public class Student {
    private String name;
    private int rollNo;
    private int[] marks; // marks for 3 subjects

    public Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / (double) marks.length;
    }

    public String calculateGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else return "F";
    }

    public void displayReport() {
        System.out.println("----- Report Card -----");
        System.out.println("Name    : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Marks   : " + Arrays.toString(marks));
        System.out.println("Total   : " + calculateTotal());
        System.out.println("Average : " + String.format("%.2f", calculateAverage()));
        System.out.println("Grade   : " + calculateGrade());
        System.out.println("------------------------\n");
    }
}