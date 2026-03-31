package com.learning.redis.rest;

import com.learning.redis.entity.Entity;
import com.learning.redis.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Rest {

    @Autowired
    private TaskService service;

    @GetMapping("/getTaskName/{id}")
    public Entity TaskName(@PathVariable String id) {

    return  service.getTaskById(id);

    }

}
