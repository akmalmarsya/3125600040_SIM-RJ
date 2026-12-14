import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Clinic {
    private String code;
    private String name;
    private List<Doctor> doctors;

    public Clinic(String code, String name) {
        this.code = code;
        this.name = name;
        this.doctors = new ArrayList<Doctor>();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void addDoctor(Doctor doctor) {
        if (!doctors.contains(doctor)) {
            doctors.add(doctor);
            doctor.setClinic(this);
        }
    }

    public List<Doctor> getDoctors() {
        return Collections.unmodifiableList(doctors);
    }
}
