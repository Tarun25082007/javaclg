import java.io.*;
class PatientRecord<T1, T2> {
    T1 id;
    T2 doctor;
    void addRecord(T1 patientID, T2 doctorAssigned) {
        id = patientID;
        doctor = doctorAssigned;
    }
    void displayRecord() {
        System.out.println("ID: " + id + ", Doctor: " + doctor);
    }
}
public class generics {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PatientRecord<String, String> p1 = new PatientRecord<>();
        System.out.print("Enter Alphanumeric Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc1 = br.readLine();
        p1.addRecord(id1, doc1);
        PatientRecord<String, String> p2 = new PatientRecord<>();
        System.out.print("Enter Numeric Patient ID: ");
        String id2 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc2 = br.readLine();
        p2.addRecord(id2, doc2);
        System.out.println("\n--- Patient Records ---");
        p1.displayRecord();
        p2.displayRecord();
    }
}