package com.example.Entity;

import jakarta.persistence.*;


@Entity
@Table(name="enquiry")
public class Enquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer enqId;
    private String studentName;
    private String studentPhn;
    private String classMode;
    private String course;
    private String enqStatus;
    @ManyToOne
    @JoinColumn(name="consellor_id")
    private Consellor consellor;

    public Integer getEnqId() {
        return enqId;
    }

    public void setEnqId(Integer enqId) {
        this.enqId = enqId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentPhn() {
        return studentPhn;
    }

    public void setStudentPhn(String studentPhn) {
        this.studentPhn = studentPhn;
    }

    public String getClassMode() {
        return classMode;
    }

    public void setClassMode(String classMode) {
        this.classMode = classMode;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEnqStatus() {
        return enqStatus;
    }

    public void setEnqStatus(String enqStatus) {
        this.enqStatus = enqStatus;
    }

    public Consellor getConsellor() {
        return consellor;
    }

    public void setConsellor(Consellor consellor) {
        this.consellor = consellor;
    }
}
