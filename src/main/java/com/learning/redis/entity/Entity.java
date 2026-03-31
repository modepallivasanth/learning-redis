package com.learning.redis.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

@jakarta.persistence.Entity

@Table(name = "tasks")
public class Entity  implements Serializable {

    private static final long serialVersionUID = 1L; // ✅ add this too


    public Entity() {          // ← This is mandatory for JPA/Hibernate
    }


    @Id
    private String id;
    private String name;
    private String taskName;
    private String status;



    public Entity(String id, String name, String taskName, String status) {
        this.id = id;
        this.name = name;
        this.taskName = taskName;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
