package com.example.Entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name="consellor")
public class Consellor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer consellorId;
    private String name;
    private String email;
    private String pwd;
    private String phno;

    @OneToMany(mappedBy ="consellor" , cascade = CascadeType.ALL)
    private Set<Enquiry > enquiries;

    public Integer getConsellorId() {
        return consellorId;
    }

    public void setConsellorId(Integer consellorId) {
        this.consellorId = consellorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public Set<Enquiry> getEnquiries() {
        return enquiries;
    }

    public void setEnquiries(Set<Enquiry> enquiries) {
        this.enquiries = enquiries;
    }



}
