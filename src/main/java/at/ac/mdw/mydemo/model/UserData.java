package at.ac.mdw.mydemo.model;

import at.ac.mdw.mydemo.domain.User;

public class UserData {
    
    private Long id;
    private String firstname;
    private String lastname;

    public UserData() {
        super();
    }

    public UserData(Long id, String firstname, String lastname) {
        super();
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public UserData(User user) {
        super();
        this.id = user.getId();
        this.firstname = user.getFirstname();
        this.lastname = user.getLastname();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    
}
