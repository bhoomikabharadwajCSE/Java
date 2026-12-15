import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class PlacementStudent {
    String usn;
    String name;
    String branch;
    double cgpa;

    PlacementStudent(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        ArrayList<PlacementStudent> studentList = new ArrayList<>();
        HashMap<String, PlacementStudent> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- College Placement Registration ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine().toUpperCase();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student with USN " + usn + " is already registered.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    PlacementStudent s = new PlacementStudent(usn, name, branch, cgpa);
                    studentList.add(s);
                    studentMap.put(usn, s);
                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine().toUpperCase();
                    PlacementStudent found = studentMap.get(searchUsn);
                    if (found != null) {
                        System.out.println("Record Found -> " + found);
                    } else {
                        System.out.println("No student found with USN " + searchUsn + ".");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String remUsn = sc.nextLine().toUpperCase();
                    PlacementStudent removed = studentMap.remove(remUsn);
                    if (removed != null) {
                        studentList.remove(removed);
                        System.out.println("Student record removed successfully.");
                    } else {
                        System.out.println("No student found with USN " + remUsn + ".");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("\n--- Registered Students ---");
                        Iterator<PlacementStudent> it = studentList.iterator();
                        while (it.hasNext()) {
                            System.out.println(it.next());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
    }
}
