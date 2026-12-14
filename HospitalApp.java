import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class HospitalApp {
    private Scanner input;
    private HospitalService hospital;
    private RegistrationOfficer officer;

    public HospitalApp() {
        input = new Scanner(System.in);
        hospital = new HospitalService(new ConsoleNotifier());
        officer = new RegistrationOfficer(
                "PET-001", "Petugas Pendaftaran", "081200000001", "PG-001");
        loadExampleData();
    }

    public static void main(String[] args) {
        HospitalApp app = new HospitalApp();
        app.run();
    }

    private void loadExampleData() {
        Clinic generalClinic = new Clinic("POLI-01", "Poli Umum");
        Clinic dentalClinic = new Clinic("POLI-02", "Poli Gigi");

        Doctor doctor1 = new Doctor("D001", "dr. Andi Pratama", "081300000001", "Dokter Umum");
        Doctor doctor2 = new Doctor("D002", "dr. Siti Rahma", "081300000002", "Dokter Gigi");

        generalClinic.addDoctor(doctor1);
        dentalClinic.addDoctor(doctor2);

        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDate dayAfterTomorrow = LocalDate.now().plusDays(2);

        doctor1.addSchedule(new DoctorSchedule(tomorrow, "09:00", 3));
        doctor1.addSchedule(new DoctorSchedule(tomorrow, "10:00", 3));
        doctor1.addSchedule(new DoctorSchedule(dayAfterTomorrow, "09:00", 3));
        doctor2.addSchedule(new DoctorSchedule(tomorrow, "10:00", 2));
        doctor2.addSchedule(new DoctorSchedule(dayAfterTomorrow, "13:00", 2));

        hospital.addClinic(generalClinic);
        hospital.addClinic(dentalClinic);
        hospital.addDoctor(doctor1);
        hospital.addDoctor(doctor2);
    }

    private void run() {
        System.out.println("===============================================");
        System.out.println(" SISTEM MANAJEMEN RAWAT JALAN & JANJI TEMU");
        System.out.println("===============================================");
        System.out.print("Petugas aktif: ");
        officer.showInfo();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readNumber("Pilih menu: ");

            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    showPatients();
                    break;
                case 3:
                    showDoctorSchedules();
                    break;
                case 4:
                    bookAppointment();
                    break;
                case 5:
                    showAppointments();
                    break;
                case 6:
                    checkInPatient();
                    break;
                case 7:
                    completeVisit();
                    break;
                case 8:
                    cancelAppointment();
                    break;
                case 9:
                    hospital.printReport();
                    break;
                case 10:
                    changeNotification();
                    break;
                case 0:
                    running = false;
                    System.out.println("Program selesai. Terima kasih.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n--------------- MENU UTAMA ---------------");
        System.out.println("1. Registrasi pasien");
        System.out.println("2. Lihat data pasien");
        System.out.println("3. Lihat dokter dan jadwal praktik");
        System.out.println("4. Buat janji temu");
        System.out.println("5. Lihat daftar janji temu");
        System.out.println("6. Check-in dan ambil nomor antrean");
        System.out.println("7. Selesaikan pemeriksaan");
        System.out.println("8. Batalkan janji temu");
        System.out.println("9. Laporan rawat jalan");
        System.out.println("10. Ubah metode notifikasi");
        System.out.println("0. Keluar");
        System.out.println("------------------------------------------");
    }

    private void registerPatient() {
        System.out.println("\n--- REGISTRASI PASIEN ---");
        String name = readText("Nama pasien: ");
        String phone = readText("Nomor telepon: ");

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Nama dan nomor telepon wajib diisi.");
            return;
        }

        Patient patient = hospital.registerPatient(name, phone);
        System.out.println("Pasien berhasil didaftarkan.");
        patient.showInfo();
        System.out.println("Nomor rekam medis: " + patient.getMedicalRecordNumber());
    }

    private void showPatients() {
        System.out.println("\n--- DATA PASIEN ---");
        List<Patient> patients = hospital.getPatients();
        if (patients.isEmpty()) {
            System.out.println("Belum ada data pasien.");
            return;
        }

        for (Patient patient : patients) {
            patient.showInfo();
            System.out.println("Nomor rekam medis: " + patient.getMedicalRecordNumber());
        }
    }

    private void showDoctorSchedules() {
        System.out.println("\n--- DOKTER DAN JADWAL PRAKTIK ---");
        for (Doctor doctor : hospital.getDoctors()) {
            doctor.showInfo();
            String clinicName = doctor.getClinic() == null ? "-" : doctor.getClinic().getName();
            System.out.println("Spesialisasi: " + doctor.getSpecialty() + " | Poli: " + clinicName);
            for (DoctorSchedule schedule : doctor.getSchedules()) {
                System.out.println("  " + schedule);
            }
        }
    }

    private void bookAppointment() {
        System.out.println("\n--- BUAT JANJI TEMU ---");
        if (hospital.getPatients().isEmpty()) {
            System.out.println("Daftarkan pasien terlebih dahulu.");
            return;
        }

        showPatients();
        String patientId = readText("ID pasien: ");
        showDoctorSchedules();
        String doctorId = readText("ID dokter: ");

        try {
            LocalDate date = LocalDate.parse(readText("Tanggal (YYYY-MM-DD): "));
            String time = readText("Jam praktik (contoh 09:00): ");
            Appointment appointment = hospital.bookAppointment(patientId, doctorId, date, time);
            System.out.println("Janji temu berhasil dibuat:");
            System.out.println(appointment);
        } catch (DateTimeParseException e) {
            System.out.println("Format tanggal salah. Gunakan YYYY-MM-DD.");
        } catch (IllegalArgumentException e) {
            System.out.println("Pemesanan gagal: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Pemesanan gagal: " + e.getMessage());
        }
    }

    private void showAppointments() {
        System.out.println("\n--- DAFTAR JANJI TEMU ---");
        List<Appointment> appointments = hospital.getAppointments();
        if (appointments.isEmpty()) {
            System.out.println("Belum ada janji temu.");
            return;
        }

        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
    }

    private void checkInPatient() {
        System.out.println("\n--- CHECK-IN PASIEN ---");
        showAppointments();
        String appointmentId = readText("ID janji temu: ");

        try {
            QueueTicket ticket = hospital.checkIn(appointmentId);
            System.out.println("Check-in berhasil.");
            System.out.println("Nomor antrean: A-" + ticket.getQueueNumber());
            System.out.println("Status antrean: " + ticket.getStatus());
        } catch (IllegalArgumentException e) {
            System.out.println("Check-in gagal: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Check-in gagal: " + e.getMessage());
        }
    }

    private void completeVisit() {
        System.out.println("\n--- SELESAIKAN PEMERIKSAAN ---");
        showAppointments();
        String appointmentId = readText("ID janji temu: ");
        String notes = readText("Catatan pemeriksaan: ");

        try {
            OutpatientVisit visit = hospital.completeVisit(appointmentId, notes);
            System.out.println("Pemeriksaan berhasil diselesaikan.");
            System.out.println(visit);
        } catch (IllegalArgumentException e) {
            System.out.println("Proses gagal: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Proses gagal: " + e.getMessage());
        }
    }

    private void cancelAppointment() {
        System.out.println("\n--- BATALKAN JANJI TEMU ---");
        showAppointments();
        String appointmentId = readText("ID janji temu: ");

        try {
            hospital.cancelAppointment(appointmentId);
            System.out.println("Janji temu berhasil dibatalkan.");
        } catch (IllegalArgumentException e) {
            System.out.println("Pembatalan gagal: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Pembatalan gagal: " + e.getMessage());
        }
    }

    private void changeNotification() {
        System.out.println("\n1. Notifikasi console");
        System.out.println("2. Simulasi email");
        int choice = readNumber("Pilih metode notifikasi: ");

        // Strategy Pattern: layanan menerima interface, bukan class tertentu.
        Notifiable notifier;
        if (choice == 1) {
            notifier = new ConsoleNotifier();
        } else if (choice == 2) {
            notifier = new EmailNotifier();
        } else {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }

        hospital.setNotifier(notifier);
        System.out.println("Metode notifikasi berhasil diubah.");
    }

    private String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    private int readNumber(String message) {
        while (true) {
            String value = readText(message);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar.");
            }
        }
    }
}
