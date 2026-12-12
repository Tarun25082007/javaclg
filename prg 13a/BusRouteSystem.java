import java.util.*;

public class BusRouteSystem {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1.Add First 2.Add Last 3.Add at Pos 4.Remove by Name");
            System.out.println("5.Remove by Pos 6.Search 7.Display 0.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Stop name: ");
                    route.addFirst(sc.nextLine());
                    System.out.println("Added at beginning.");
                    break;

                case 2:
                    System.out.print("Stop name: ");
                    route.addLast(sc.nextLine());
                    System.out.println("Added at end.");
                    break;

                case 3:
                    System.out.print("Position: ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Stop name: ");
                    String s3 = sc.nextLine();
                    if (pos < 0 || pos > route.size())
                        System.out.println("Invalid position!");
                    else {
                        route.add(pos, s3);
                        System.out.println("Added '" + s3 + "' at position " + pos + ".");
                    }
                    break;

                case 4:
                    System.out.print("Stop name to remove: ");
                    String s4 = sc.nextLine();
                    System.out.println(route.remove(s4) ? "Removed '" + s4 + "'." : "Stop '" + s4 + "' not found.");
                    break;

                case 5:
                    System.out.print("Position to remove: ");
                    int rpos = sc.nextInt();
                    sc.nextLine();
                    if (rpos < 0 || rpos >= route.size())
                        System.out.println("Invalid position!");
                    else
                        System.out.println("Removed '" + route.remove(rpos) + "' from position " + rpos + ".");
                    break;

                case 6:
                    System.out.print("Stop name to search: ");
                    String s6 = sc.nextLine();
                    int idx = route.indexOf(s6);
                    System.out.println(idx != -1 ? "Found at position " + idx + "." : "Stop '" + s6 + "' not found.");
                    break;

                case 7:
                    System.out.println(route.isEmpty() ? "Route is empty." : "Bus Route: " + route);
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