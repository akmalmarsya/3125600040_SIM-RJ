import java.time.LocalDate;

public class OutpatientVisit {
    private String id;
    private Appointment appointment;
    private LocalDate visitDate;
    private String notes;

    public OutpatientVisit(String id, Appointment appointment, String notes) {
        this.id = id;
        this.appointment = appointment;
        this.visitDate = appointment.getDate();
        this.notes = notes;
    }

    public String getId() {
        return id;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        return id + " | " + visitDate
                + " | Pasien: " + appointment.getPatient().getName()
                + " | Dokter: " + appointment.getDoctor().getName()
                + " | Catatan: " + notes;
    }
}
