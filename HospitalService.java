import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HospitalService {
    private List<Patient> patients;
    private List<Clinic> clinics;
    private List<Doctor> doctors;
    private List<Appointment> appointments;
    private List<OutpatientVisit> visits;
    private Notifiable notifier;
    private int nextPatientNumber;
    private int nextAppointmentNumber;
    private int nextQueueNumber;
    private int nextVisitNumber;

    public HospitalService(Notifiable notifier) {
        this.patients = new ArrayList<Patient>();
        this.clinics = new ArrayList<Clinic>();
        this.doctors = new ArrayList<Doctor>();
        this.appointments = new ArrayList<Appointment>();
        this.visits = new ArrayList<OutpatientVisit>();
        this.notifier = notifier;
        this.nextPatientNumber = 1;
        this.nextAppointmentNumber = 1;
        this.nextQueueNumber = 1;
        this.nextVisitNumber = 1;
    }

    public void setNotifier(Notifiable notifier) {
        this.notifier = notifier;
    }

    public void addClinic(Clinic clinic) {
        clinics.add(clinic);
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public Patient registerPatient(String name, String phone) {
        String id = String.format("PAT-%03d", nextPatientNumber);
        String medicalRecordNumber = String.format("RM-%03d", nextPatientNumber);
        nextPatientNumber++;

        Patient patient = new Patient(id, name, phone, medicalRecordNumber);
        patients.add(patient);
        return patient;
    }

    public Patient findPatient(String id) {
        for (Patient patient : patients) {
            if (patient.getId().equalsIgnoreCase(id)) {
                return patient;
            }
        }
        return null;
    }

    public Doctor findDoctor(String id) {
        for (Doctor doctor : doctors) {
            if (doctor.getId().equalsIgnoreCase(id)) {
                return doctor;
            }
        }
        return null;
    }

    public Appointment findAppointment(String id) {
        for (Appointment appointment : appointments) {
            if (appointment.getId().equalsIgnoreCase(id)) {
                return appointment;
            }
        }
        return null;
    }

    public Appointment bookAppointment(String patientId, String doctorId,
            LocalDate date, String time) {
        Patient patient = findPatient(patientId);
        Doctor doctor = findDoctor(doctorId);

        if (patient == null) {
            throw new IllegalArgumentException("Pasien tidak ditemukan.");
        }
        if (doctor == null) {
            throw new IllegalArgumentException("Dokter tidak ditemukan.");
        }
        if (!doctor.isAvailable(date, time)) {
            throw new IllegalStateException("Jadwal tidak tersedia atau kuota sudah penuh.");
        }

        DoctorSchedule schedule = doctor.findAvailableSchedule(date, time);
        schedule.bookSlot();

        String id = String.format("APT-%03d", nextAppointmentNumber);
        nextAppointmentNumber++;
        Appointment appointment = new Appointment(id, patient, doctor, schedule);
        appointments.add(appointment);

        notifier.sendNotification(patient.getName(),
                "Janji temu " + id + " berhasil dibuat pada " + date + " pukul " + time + ".");
        return appointment;
    }

    public QueueTicket checkIn(String appointmentId) {
        Appointment appointment = findAppointment(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("Janji temu tidak ditemukan.");
        }

        QueueTicket ticket = appointment.checkIn(nextQueueNumber);
        nextQueueNumber++;
        return ticket;
    }

    public OutpatientVisit completeVisit(String appointmentId, String notes) {
        Appointment appointment = findAppointment(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("Janji temu tidak ditemukan.");
        }

        appointment.complete();
        String id = String.format("VIS-%03d", nextVisitNumber);
        nextVisitNumber++;
        OutpatientVisit visit = new OutpatientVisit(id, appointment, notes);
        visits.add(visit);
        return visit;
    }

    public void cancelAppointment(String appointmentId) {
        Appointment appointment = findAppointment(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("Janji temu tidak ditemukan.");
        }

        appointment.cancel();
        notifier.sendNotification(appointment.getPatient().getName(),
                "Janji temu " + appointmentId + " telah dibatalkan.");
    }

    public void printReport() {
        int booked = 0;
        int checkedIn = 0;
        int completed = 0;
        int cancelled = 0;

        for (Appointment appointment : appointments) {
            if (Appointment.BOOKED.equals(appointment.getStatus())) {
                booked++;
            } else if (Appointment.CHECKED_IN.equals(appointment.getStatus())) {
                checkedIn++;
            } else if (Appointment.COMPLETED.equals(appointment.getStatus())) {
                completed++;
            } else if (Appointment.CANCELLED.equals(appointment.getStatus())) {
                cancelled++;
            }
        }

        System.out.println("\n========== LAPORAN RAWAT JALAN ==========");
        System.out.println("Jumlah pasien       : " + patients.size());
        System.out.println("Jumlah janji temu   : " + appointments.size());
        System.out.println("Masih terdaftar     : " + booked);
        System.out.println("Sudah check-in      : " + checkedIn);
        System.out.println("Pemeriksaan selesai : " + completed);
        System.out.println("Dibatalkan          : " + cancelled);
        System.out.println("Jumlah kunjungan    : " + visits.size());
        System.out.println("=========================================");

        if (!visits.isEmpty()) {
            System.out.println("RIWAYAT KUNJUNGAN:");
            for (OutpatientVisit visit : visits) {
                System.out.println(visit);
            }
        }
    }

    public List<Patient> getPatients() {
        return Collections.unmodifiableList(patients);
    }

    public List<Clinic> getClinics() {
        return Collections.unmodifiableList(clinics);
    }

    public List<Doctor> getDoctors() {
        return Collections.unmodifiableList(doctors);
    }

    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    public List<OutpatientVisit> getVisits() {
        return Collections.unmodifiableList(visits);
    }
}
