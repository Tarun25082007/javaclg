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
        System.out.print("Enter Alphanumeric ID & Doctor: ");
        p1.addRecord(br.readLine(), br.readLine());

        PatientRecord<String, String> p2 = new PatientRecord<>();
        System.out.print("Enter Numeric ID & Doctor: ");
        p2.addRecord(br.readLine(), br.readLine());

        p1.displayRecord();
        p2.displayRecord();
    }
}
