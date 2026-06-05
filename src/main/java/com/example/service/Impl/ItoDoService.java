package com.example.service.Impl;

import com.example.entites.toDo;

import java.util.List;
import com.example.entites.toDoUpdate;

public interface ItoDoService {

    public toDo savetodo(toDo todo);

    public List<toDo> getAllJobs();

    public toDo findByTitle(String title);

    public toDo deletePost(String id);

    public toDo updateTodo(String id, toDoUpdate update);

    public toDo toggleCompleted(String id);

    public boolean isEmpty(String id);

}
