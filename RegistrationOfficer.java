public class RegistrationOfficer extends Person {
    private String employeeNumber;

    public RegistrationOfficer(String id, String name, String phone, String employeeNumber) {
        super(id, name, phone);
        this.employeeNumber = employeeNumber;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    @Override
    public String getRole() {
        return "Petugas Pendaftaran";
    }
}
