package com.ToDoListJPA.ToDoListJPA.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "todolist")

public class ToDoList {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String work;

    public ToDoList(Long id, String work) {
        this.id = id;
        this.work = work;
    }

    public ToDoList() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }
}