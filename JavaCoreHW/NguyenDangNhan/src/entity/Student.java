package entity;

import java.time.LocalDate;

public class Student {
    private int id;
    private String fullName;
    private String email;
    private LocalDate date;
    private Major major;

    public Student(){
    }

    public Student(int id, String fullName, String email, LocalDate date, Major major) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.date = date;
        this.major = major;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Major getMajor() {
        return major;
    }

    public void setMajor(Major major) {
        this.major = major;
    }
}
