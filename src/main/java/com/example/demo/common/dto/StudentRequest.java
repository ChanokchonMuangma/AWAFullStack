package com.example.demo.common.dto;

public class StudentRequest {
    private Long id;
    private String name;
    private String name_id;
    private String subject;
    private float score;
    private String grade;

    public void setID(Long id) {
        this.id = id;
    }

    public Long getID() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName_ID(String name_id) {
        this.name_id = name_id;
    }

    public String getName_ID() {
        return name_id;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public float getScore() {
        return score;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getGrade() {
        return grade;
    }
}
