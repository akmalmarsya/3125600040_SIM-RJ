import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Doctor extends Person implements Schedulable {
    private String specialty;
    private Clinic clinic;
    private List<DoctorSchedule> schedules;

    public Doctor(String id, String name, String phone, String specialty) {
        super(id, name, phone);
        this.specialty = specialty;
        this.schedules = new ArrayList<DoctorSchedule>();
    }

    public String getSpecialty() {
        return specialty;
    }

    public Clinic getClinic() {
        return clinic;
    }

    public void setClinic(Clinic clinic) {
        this.clinic = clinic;
    }

    public void addSchedule(DoctorSchedule schedule) {
        schedules.add(schedule);
    }

    public List<DoctorSchedule> getSchedules() {
        return Collections.unmodifiableList(schedules);
    }

    public DoctorSchedule findAvailableSchedule(LocalDate date, String time) {
        for (DoctorSchedule schedule : schedules) {
            if (schedule.getDate().equals(date)
                    && schedule.getTime().equals(time)
                    && schedule.hasAvailableSlot()) {
                return schedule;
            }
        }
        return null;
    }

    @Override
    public boolean isAvailable(LocalDate date, String time) {
        return findAvailableSchedule(date, time) != null;
    }

    @Override
    public String getRole() {
        return "Dokter";
    }
}
