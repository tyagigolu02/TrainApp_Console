public class User {
    private String username;
    private String password;
    private String email;
    private String fullname;
    private String contact;

    public User(String password, String username, String email, String fullname, String contact) {
        this.password = password;
        this.username = username;
        this.email = email;
        this.fullname = fullname;
        this.contact = contact;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return fullname + " | "+username;
    }
}
