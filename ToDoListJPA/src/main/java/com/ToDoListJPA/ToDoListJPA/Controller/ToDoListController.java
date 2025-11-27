package com.ToDoListJPA.ToDoListJPA.Controller;

import com.ToDoListJPA.ToDoListJPA.Entity.ToDoList;
import com.ToDoListJPA.ToDoListJPA.Service.ToDoListService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/today")
public class ToDoListController {
    private  final ToDoListService toDoListService;

    public  ToDoListController(ToDoListService toDoListService){
        this.toDoListService = toDoListService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<ToDoList>> findAll(){

        return new ResponseEntity<>(toDoListService.findAll(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<String > add(@RequestBody ToDoList toDoList){
        return new ResponseEntity<>(toDoListService.add(toDoList),HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public  ResponseEntity<ToDoList> getById(@PathVariable long id){
        return new ResponseEntity<>(toDoListService.getById(id),HttpStatus.OK);
    }
}