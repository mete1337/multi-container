package com.example.repository;

import com.example.entites.toDo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface toDoRepository extends MongoRepository<toDo, String> {


    List<toDo> findAll();


    toDo findByTitle(String title);

    default toDo findByIdOrNull(String id) {
        return findById(id).orElse(null);
    }
}