package com.example.controller;

import com.example.entites.toDo;
import com.example.entites.toDoUpdate;
import com.example.service.Impl.ItoDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class toDoController {

    @Autowired
    private ItoDoService toDoService;

    @PostMapping(path = "/save")
    public toDo saveTodo(@RequestBody toDo todo) {
        return toDoService.savetodo(todo);
    }

    @GetMapping(path = "/list")
    public List<toDo> getJobs() {
        List<toDo> jobsList = toDoService.getAllJobs();
        return jobsList;
    }

    @GetMapping(path = "/list/{title}")
    public toDo getJob(@PathVariable("title") String title) {
        return toDoService.findByTitle(title);
    }

    @DeleteMapping(path = "/delete/{id}")
    public toDo deleteTodo(@PathVariable("id") String id) {
        return toDoService.deletePost(id);
    }

    @PutMapping(path = "/update/{id}")
    public toDo updateTodo(@PathVariable(name = "id") String id, @RequestBody toDoUpdate uptadedTodo) {
        return toDoService.updateTodo(id, uptadedTodo);
    }
    @PatchMapping(path = "/toggle/{id}")
    public toDo toggleCompleted(@PathVariable(name = "id") String id) {
        return toDoService.toggleCompleted(id);
    }

}
