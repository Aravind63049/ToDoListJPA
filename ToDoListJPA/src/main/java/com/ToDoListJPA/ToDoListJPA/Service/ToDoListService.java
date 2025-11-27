package com.ToDoListJPA.ToDoListJPA.Service;

import com.ToDoListJPA.ToDoListJPA.Entity.ToDoList;
import com.ToDoListJPA.ToDoListJPA.Repository.ToDoListRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoListService {
    private  final ToDoListRepository toDoListRepository;

    public ToDoListService(ToDoListRepository toDoListRepository){
        this.toDoListRepository = toDoListRepository;
    }
    public List<ToDoList> findAll(){
        return toDoListRepository.findAll();
    }
    public String add(ToDoList toDoList){
        toDoListRepository.save(toDoList);
        return "Added work";
    }
    public ToDoList getById(long id){
        return toDoListRepository.findById(id).get();
    }
}
