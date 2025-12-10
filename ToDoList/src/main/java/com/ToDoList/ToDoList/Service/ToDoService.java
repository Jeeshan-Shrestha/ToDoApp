package com.ToDoList.ToDoList.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ToDoList.ToDoList.Model.ToDo;
import com.ToDoList.ToDoList.Repository.ToDoRepo;

@Service
public class ToDoService {
    
    @Autowired
    private ToDoRepo toDoRepo;

    @Autowired
    private ConverterService converter;

    public List<ToDo> getAllToDo(){
        return toDoRepo.findAll();
    }

    public String deleteById(String id){
        if (toDoRepo.findById(id) == null){
            throw new RuntimeException("no matching todo found");
        }
        toDoRepo.deleteById(id);
        return "deleted successfully";
    }

    public String addTodo(ToDo todo){
        toDoRepo.save(todo);
        return "saved successfully";
    }

}
