package com.ToDoList.ToDoList.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.ToDoList.ToDoList.Model.ToDo;

@Repository
public interface ToDoRepo extends MongoRepository<ToDo, String>{
    
    public void deleteById(String id);

}
