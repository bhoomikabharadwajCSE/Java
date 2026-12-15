import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteSystem {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bus Route Management ---");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at specified position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    route.addFirst(sc.nextLine());
                    System.out.println("Bus stop added at the beginning.");
                    break;
                case 2:
                    System.out.print("Enter stop name: ");
                    route.addLast(sc.nextLine());
                    System.out.println("Bus stop added at the end.");
                    break;
                case 3:
                    System.out.print("Enter position (0 to " + route.size() + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 0 && pos <= route.size()) {
                        System.out.print("Enter stop name: ");
                        route.add(pos, sc.nextLine());
                        System.out.println("Bus stop added at position " + pos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;
                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String remName = sc.nextLine();
                    if (route.remove(remName)) {
                        System.out.println("Bus stop \"" + remName + "\" removed successfully.");
                    } else {
                        System.out.println("Bus stop \"" + remName + "\" not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                    int remPos = sc.nextInt();
                    sc.nextLine();
                    if (remPos >= 0 && remPos < route.size()) {
                        String removed = route.remove(remPos);
                        System.out.println("Bus stop \"" + removed + "\" removed successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;
                case 6:
                    System.out.print("Enter stop name to search: ");
                    String searchName = sc.nextLine();
                    int index = route.indexOf(searchName);
                    if (index != -1) {
                        System.out.println("Bus stop \"" + searchName + "\" found at position " + index + ".");
                    } else {
                        System.out.println("Bus stop \"" + searchName + "\" not found.");
                    }
                    break;
                case 7:
                    if (route.isEmpty()) {
                        System.out.println("Route is currently empty.");
                    } else {
                        System.out.println("Bus Route Sequence: " + String.join(" -> ", route));
                    }
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        sc.close();
    }
}
