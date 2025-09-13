package com.spring.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class TaskEntity {

    @Id
    private String taskname;  // primary key

    private String timetocompletetask;

    @ManyToOne
    @JoinColumn(name = "user_id") // or username depending on UserEntity PK
    private UserEntity userEntity;

    // Getters and Setters
    public String getTaskname() {
        return taskname;
    }

    public void setTaskname(String taskname) {
        this.taskname = taskname;
    }

    public String getTimetocompletetask() {
        return timetocompletetask;
    }

    public void setTimetocompletetask(String timetocompletetask) {
        this.timetocompletetask = timetocompletetask;
    }

    public UserEntity getUserEntity() {
        return userEntity;
    }

    public void setUserEntity(UserEntity userEntity) {
        this.userEntity = userEntity;
    }
}
