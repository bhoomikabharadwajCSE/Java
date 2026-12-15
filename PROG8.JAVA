import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class ExamStudent {
    String usn;
    String name;
    Integer marks;
    Result resultStatus;

    ExamStudent(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks;
        calculateResult();
    }

    void calculateResult() {
        int m = this.marks;
        if (m == -1) {
            resultStatus = Result.ABSENT;
        } else if (m >= 40) {
            resultStatus = Result.PASS;
        } else {
            resultStatus = Result.FAIL;
        }
    }

    void displayResult() {
        int unboxedMarks = this.marks;
        System.out.println("USN: " + usn + " | Name: " + name + " | Marks: " + unboxedMarks + " | Status: " + resultStatus);
    }
}

public class ExamResultDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        ExamStudent[] students = new ExamStudent[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("USN: ");
            String usn = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Marks (-1 for Absent): ");
            int marks = sc.nextInt();
            sc.nextLine();

            students[i] = new ExamStudent(usn, name, marks);
        }

        System.out.println("\n--- Examination Results ---");
        for (ExamStudent s : students) {
            s.displayResult();
        }

        sc.close();
    }
}
