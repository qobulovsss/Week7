public class Pilot extends Person {
    private String licenseNumber;
    private int flightHours;
    public Pilot(String name, Address address, String email, String phone,
                 Account account, String licenseNumber, int flightHours) {
        super(name, address, email, phone, account);
        this.licenseNumber = licenseNumber;
        this.flightHours = flightHours;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    public int getFlightHours() {
        return flightHours;
    }
    public void setFlightHours(int flightHours) {
        this.flightHours = flightHours;
    }
}
