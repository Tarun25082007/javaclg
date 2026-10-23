
 abstract class Student {
 String name ;
 int usn;
    public abstract void writeexam();
    public void displaydetails() {
        System.out.printf("student details are");
        writeexam();
    }
}
 class EngineeringStudent extends Student {
    public EngineeringStudent( String name,int usn) {
        super.name = name ;
        super.usn = usn;
    }
    @Override
    public void writeexam() {
       System.out.println("Engineering student , name = "+name+",usn = "+usn);
    }
}
 class MedicalStudent extends Student {
   public MedicalStudent( String name,int usn) {
        super.name = name ;
        super.usn = usn;
    }

    @Override
    public void writeexam() {
        System.out.println("Medical student , name = "+name+",usn = "+usn);
    }
}public class exam  {                                k
    public static void main(String[] args) {
        EngineeringStudent Es = new EngineeringStudent("gopal",127);
        Es.displaydetails();
             MedicalStudent Ms = new MedicalStudent("govind",157);
              Ms.displaydetails();
    }
}
