public class Patient extends Person {
    private String medicalRecordNumber;

    public Patient(String id, String name, String phone, String medicalRecordNumber) {
        super(id, name, phone);
        this.medicalRecordNumber = medicalRecordNumber;
    }

    public String getMedicalRecordNumber() {
        return medicalRecordNumber;
    }

    @Override
    public String getRole() {
        return "Pasien";
    }
}
