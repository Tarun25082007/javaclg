import java.util.*;
public class BusRouteSystem {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== BUS ROUTE MENU =====");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a stop");
            System.out.println("7. Display route");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    String s1 = sc.nextLine();
                    route.addFirst(s1);
                    System.out.println("Added '" + s1 + "' at beginning.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    String s2 = sc.nextLine();
                    route.addLast(s2);
                    System.out.println("Added '" + s2 + "' at end.");
                    break;

                case 3:
                    System.out.print("Enter position (0-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter stop name: ");
                    String s3 = sc.nextLine();
                    if (pos < 0 || pos > route.size()) {
                        System.out.println("Invalid position!");
                    } else {
                        route.add(pos, s3);
                        System.out.println("Added '" + s3 + "' at position " + pos + ".");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String s4 = sc.nextLine();
                    if (route.remove(s4)) {
                        System.out.println("Removed '" + s4 + "'.");
                    } else {
                        System.out.println("Stop '" + s4 + "' not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0-based): ");
                    int rpos = sc.nextInt();
                    sc.nextLine();
                    if (rpos < 0 || rpos >= route.size()) {
                        System.out.println("Invalid position!");
                    } else {
                        String removed = route.remove(rpos);
                        System.out.println("Removed '" + removed + "' from position " + rpos + ".");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    String s6 = sc.nextLine();
                    int idx = route.indexOf(s6);
                    if (idx != -1) {
                        System.out.println("Stop '" + s6 + "' found at position " + idx + ".");
                    } else {
                        System.out.println("Stop '" + s6 + "' not found.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("Route is empty.");
                    } else {
                        System.out.println("Bus Route: " + route);
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}