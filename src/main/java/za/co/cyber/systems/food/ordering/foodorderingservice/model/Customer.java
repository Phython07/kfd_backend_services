package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;

public class Customer {

    @Id
    private String id;
    private String firstname;
    private String customerId;
    private String lastname;
    private String email;
    private String phone;
    private String dateCreated;
    private String dateModified;
    private String secret;

    public Customer(){}

    public Customer(String id, String firstname, String lastname, String email, String phone, String dateCreated, String dateModified, String secret, String customerId) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.dateCreated = dateCreated;
        this.dateModified = dateModified;
        this.secret = secret;
        this.customerId = customerId;
    }

    public Customer(String firstname, String lastname, String email, String phone, String dateCreated, String dateModified, String secret,String customerId) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.dateCreated = dateCreated;
        this.dateModified = dateModified;
        this.secret = secret;
        this.customerId = customerId;

    }

    public Customer(String firstname, String lastname, String email, String phone, String dateCreated, String dateModified, String customerId) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.dateCreated = dateCreated;
        this.dateModified = dateModified;
        this.customerId = customerId;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getDateModified() {
        return dateModified;
    }

    public void setDateModified(String dateModified) {
        this.dateModified = dateModified;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
}
