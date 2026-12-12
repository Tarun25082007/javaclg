import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}
class Student {
    String usn, name;
    Integer marks;   
    Result status;

    Student(String usn, String name, Integer marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
        this.status = getResult();
    }

    Result getResult() {
        int m = marks;   
        if (m == -1)
            return Result.ABSENT;
        else if (m >= 40)
            return Result.PASS;
        else
            return Result.FAIL;
    }

    void display() {
        System.out.println(usn + " | " + name + " | Marks: " + marks + " | Result: " + status);
    }
}
public class enume{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for ABSENT): ");
        int m = sc.nextInt();

        Integer marks = m;  

        Student s = new Student(usn, name, marks);
        s.display();

        sc.close();
    }
}