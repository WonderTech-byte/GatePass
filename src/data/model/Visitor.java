package data.model;

public class Visitor {
    private int id;
    private String fullName;
    private String purposeOfComing;
    private String phoneNumber;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPurposeOfComing() {
        return purposeOfComing;
    }

    public void setPurposeOfComing(String purposeOfComing) {
        this.purposeOfComing = purposeOfComing;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
