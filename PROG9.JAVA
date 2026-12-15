import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor Assigned: " + doctorAssigned);
    }
}

public class HospitalRecordDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphaPatient = new PatientRecord<>();
        System.out.println("Enter details for Patient 1 (Alphanumeric ID):");
        System.out.print("Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Doctor Assigned: ");
        String doc1 = br.readLine();
        alphaPatient.addRecord(id1, doc1);

        PatientRecord<String, String> numericStringPatient = new PatientRecord<>();
        System.out.println("\nEnter details for Patient 2 (Numeric ID as String):");
        System.out.print("Patient ID: ");
        String id2 = br.readLine();
        System.out.print("Doctor Assigned: ");
        String doc2 = br.readLine();
        numericStringPatient.addRecord(id2, doc2);

        System.out.println("\n--- Hospital Patient Records ---");
        alphaPatient.displayRecord();
        numericStringPatient.displayRecord();
    }
}
