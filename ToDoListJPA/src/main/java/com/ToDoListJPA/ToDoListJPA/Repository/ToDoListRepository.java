package com.ToDoListJPA.ToDoListJPA.Repository;

import com.ToDoListJPA.ToDoListJPA.Entity.ToDoList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoListRepository extends JpaRepository<ToDoList,Long> {
}
