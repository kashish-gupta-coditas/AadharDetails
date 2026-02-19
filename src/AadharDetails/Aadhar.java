package AadharDetails;

import java.time.LocalDate;


public class Aadhar {
    private long aadharId;
    private String name;
    private String fatherName;
    private String address;
    private long phoneNumber;
    private LocalDate dob;

    public Aadhar() {
    }

    public Aadhar(long aadharId, String name, String fatherName, String address, long phoneNumber, LocalDate dob) {
        this.aadharId = aadharId;
        this.name = name;
        this.fatherName = fatherName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
    }

    public long getAadharId() {
        return aadharId;
    }

    public void setAadharId(long aadharId) {
        this.aadharId = aadharId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    @Override
    public String toString() {
        return "Aadhar{" +
                "aadharId=" + aadharId +
                ", name='" + name + '\'' +
                ", fatherName='" + fatherName + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber=" + phoneNumber +
                ", dob=" + dob +
                '}';
    }
}
