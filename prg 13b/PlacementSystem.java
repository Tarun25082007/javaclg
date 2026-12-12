import java.util.*;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn; this.name = name; this.branch = branch; this.cgpa = cgpa;
    }
    void display() {
        System.out.println(usn + " | " + name + " | " + branch + " | CGPA: " + cgpa);
    }
}

public class PlacementSystem {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;
            System.out.println("\n1.Register 2.Search 3.Remove 4.Display 0.Exit");
        do {

            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("USN Name Branch CGPA: ");
                    String usn = sc.nextLine(), name = sc.nextLine(),
                           branch = sc.nextLine();
                    double cgpa = sc.nextDouble(); sc.nextLine();
                    Student s = new Student(usn, name, branch, cgpa);
                    list.add(s);
                    map.put(usn, s);
                    System.out.println("Registered!");
                    break;

                case 2:
                    System.out.print("USN to search: ");
                    Student f = map.get(sc.nextLine());
                    if (f != null) f.display();
                    else System.out.println("Not found.");
                    break;

                case 3:
                    System.out.print("USN to remove: ");
                    Student r = map.remove(sc.nextLine());
                    if (r != null) { list.remove(r); System.out.println("Removed!"); }
                    else System.out.println("Not found.");
                    break;

                case 4:
                    if (list.isEmpty()) System.out.println("No students.");
                    else {
                        Iterator<Student> it = list.iterator();
                        while (it.hasNext()) it.next().display();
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