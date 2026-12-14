import java.time.LocalDate;

public class Appointment {
    public static final String BOOKED = "TERDAFTAR";
    public static final String CHECKED_IN = "CHECK_IN";
    public static final String COMPLETED = "SELESAI";
    public static final String CANCELLED = "DIBATALKAN";

    private String id;
    private Patient patient;
    private Doctor doctor;
    private DoctorSchedule schedule;
    private String status;
    private QueueTicket queueTicket;

    public Appointment(String id, Patient patient, Doctor doctor, DoctorSchedule schedule) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.schedule = schedule;
        this.status = BOOKED;
        this.queueTicket = null;
    }

    public String getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public DoctorSchedule getSchedule() {
        return schedule;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDate() {
        return schedule.getDate();
    }

    public QueueTicket getQueueTicket() {
        return queueTicket;
    }

    public QueueTicket checkIn(int queueNumber) {
        if (!BOOKED.equals(status)) {
            throw new IllegalStateException("Janji temu ini tidak dapat check-in.");
        }

        queueTicket = new QueueTicket(queueNumber);
        status = CHECKED_IN;
        return queueTicket;
    }

    public void complete() {
        if (!CHECKED_IN.equals(status)) {
            throw new IllegalStateException("Pasien harus check-in sebelum pemeriksaan selesai.");
        }
        status = COMPLETED;
        queueTicket.markCompleted();
    }

    public void cancel() {
        if (!BOOKED.equals(status)) {
            throw new IllegalStateException("Hanya janji temu yang belum check-in yang dapat dibatalkan.");
        }
        status = CANCELLED;
        schedule.releaseSlot();
    }

    @Override
    public String toString() {
        String clinicName = doctor.getClinic() == null ? "-" : doctor.getClinic().getName();
        return id + " | Pasien: " + patient.getName()
                + " | Dokter: " + doctor.getName()
                + " | Poli: " + clinicName
                + " | Jadwal: " + schedule.getDate() + " " + schedule.getTime()
                + " | Status: " + status;
    }
}
