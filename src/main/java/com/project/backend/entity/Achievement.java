package com.project.backend.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "achievements")
public class Achievement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category;
    private String date;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore   // 🔥 IMPORTANT FIX
    private User user;

    public Achievement() {}

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    @JsonProperty("studentName")
    public String getStudentName() {
        return user != null ? user.getName() : null;
    }

    @JsonProperty("userClass")
    public String getUserClass() {
        return user != null ? user.getUserClass() : null;
    }
}