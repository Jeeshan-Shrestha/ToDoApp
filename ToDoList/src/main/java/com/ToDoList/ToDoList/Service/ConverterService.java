package com.ToDoList.ToDoList.Service;

import org.springframework.stereotype.Service;

import com.ToDoList.ToDoList.Model.ToDo;
import com.ToDoList.ToDoList.Model.ToDoDTO;

@Service
public class ConverterService {
    

    public ToDoDTO convertToDTO(ToDo todo){
        ToDoDTO dto = new ToDoDTO();
        dto.setTitle(todo.getTitle());
        dto.setContent(todo.getContent());
        return dto;
    }

}
