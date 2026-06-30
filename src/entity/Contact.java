package model;

public class Contact {
    private String id;
    private String fullName;
    private String phone;
    private String address;
    private String email;
    private String facebook;

    public Contact(String id, String fullName, String phone,
                   String address, String email, String facebook) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
        this.email = email;
        this.facebook = facebook;
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
    public String getFacebook() { return facebook; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setEmail(String email) { this.email = email; }
    public void setFacebook(String facebook) { this.facebook = facebook; }

    public String toCSV() {
        return id + "," + fullName + "," + phone + "," +
                address + "," + email + "," + facebook;
    }

    @Override
    public String toString() {
        return id + " | " + fullName + " | " + phone + " | " +
                address + " | " + email + " | " + facebook;
    }
}