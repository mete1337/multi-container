package com.example.service;

import com.example.entites.toDoUpdate;
import com.example.entites.toDo;
import com.example.repository.toDoRepository;
import com.example.service.Impl.ItoDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class toDoService implements ItoDoService {

    @Autowired
    private toDoRepository toDoRepository;

    @Override
    public toDo savetodo(toDo todo) {
        return toDoRepository.save(todo);

    }

    @Override
    public List<toDo> getAllJobs() {
        return toDoRepository.findAll();
    }

    @Override
    public toDo findByTitle(String title) {
        return toDoRepository.findByTitle(title);
    }

    @Override
    public toDo deletePost(String id) {
        toDo job = toDoRepository.findByIdOrNull(id);
        if (job != null) {
            toDoRepository.deleteById(id);
            return job;
        }
        return null;

    }

    @Override
    public toDo updateTodo(String id, toDoUpdate update) {
        toDo existingTodo = toDoRepository.findByIdOrNull(id);
        if (existingTodo != null) {
            if (update.getTitle() != null) {
                existingTodo.setTitle(update.getTitle());
            }
            if (update.getDescription() != null) {
                existingTodo.setDescription(update.getDescription());
            }
            if (update.getDate() != null) {
                existingTodo.setDate(update.getDate());
            }

            existingTodo.setCompleted(update.isCompleted());

            return toDoRepository.save(existingTodo);
        }
        return null; // Or throw exception
    }

    @Override
    public toDo toggleCompleted(String id) {
        toDo existingTodo = toDoRepository.findByIdOrNull(id);
        if (existingTodo != null) {
            existingTodo.setCompleted(!existingTodo.isCompleted());
            return toDoRepository.save(existingTodo);
        }
        return null;
    }

    @Override
    public boolean isEmpty(String id) {
        return toDoRepository.findById(id).isPresent();
    }

}
