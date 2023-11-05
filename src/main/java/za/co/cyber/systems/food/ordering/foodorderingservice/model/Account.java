package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;

public class Account {

    @Id
    private String id;

    private String userId;
    private String userType;
    private String accNumber;
    private String secret;
    private String dateCreated;
    private String dateExpired;
    private String balance;
    private boolean withdrawable;

    public Account(){}

    public Account(String id, String userId, String userType, String accNumber, String secret, String dateCreated, String dateExpired, String balance, boolean withdrawable) {
        this.id = id;
        this.userId = userId;
        this.userType = userType;
        this.accNumber = accNumber;
        this.secret = secret;
        this.dateCreated = dateCreated;
        this.dateExpired = dateExpired;
        this.balance = balance;
        this.withdrawable = withdrawable;
    }

    public Account(String userId, String userType, String accNumber, String secret, String dateCreated, String dateExpired, String balance, boolean withdrawable) {
        this.userId = userId;
        this.userType = userType;
        this.accNumber = accNumber;
        this.secret = secret;
        this.dateCreated = dateCreated;
        this.dateExpired = dateExpired;
        this.balance = balance;
        this.withdrawable = withdrawable;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public void setAccNumber(String accNumber) {
        this.accNumber = accNumber;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getDateExpired() {
        return dateExpired;
    }

    public void setDateExpired(String dateExpired) {
        this.dateExpired = dateExpired;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public boolean isWithdrawable() {
        return withdrawable;
    }

    public void setWithdrawable(boolean withdrawable) {
        this.withdrawable = withdrawable;
    }


    @Override
    public String toString() {
        return "Account{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", userType='" + userType + '\'' +
                ", accNumber='" + accNumber + '\'' +
                ", secret='" + secret + '\'' +
                ", dateCreated='" + dateCreated + '\'' +
                ", dateExpired='" + dateExpired + '\'' +
                ", balance='" + balance + '\'' +
                ", withdrawable=" + withdrawable +
                '}';
    }
}
