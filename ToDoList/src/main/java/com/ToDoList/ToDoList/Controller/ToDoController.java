package com.ToDoList.ToDoList.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ToDoList.ToDoList.Model.BackendResponse;
import com.ToDoList.ToDoList.Model.ToDo;
import com.ToDoList.ToDoList.Model.ToDoDTO;
import com.ToDoList.ToDoList.Service.ToDoService;

@RestController
@RequestMapping("/todo")
@CrossOrigin(origins = "http://localhost:3000")
public class ToDoController {

    @Autowired
    private ToDoService todoService;
    
    @GetMapping
    public ResponseEntity<BackendResponse> getAllToDo(){
        List<ToDo> message = todoService.getAllToDo();
        return ResponseEntity.ok().body(new BackendResponse(true,message));
    }

    @DeleteMapping
    public ResponseEntity<BackendResponse> deleteById(@RequestParam String id){
        String message = todoService.deleteById(id);
        return ResponseEntity.ok().body(new BackendResponse(true,message));
    }

    @PostMapping
    public ResponseEntity<BackendResponse> addTodo(@RequestBody ToDo todo){
        String message = todoService.addTodo(todo);
        return ResponseEntity.ok().body(new BackendResponse(true,message));
    }

}
