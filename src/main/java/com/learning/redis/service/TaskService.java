package com.learning.redis.service;

import com.learning.redis.entity.Entity;
import com.learning.redis.repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


import java.util.concurrent.TimeUnit;

@Service
public class TaskService {

    @Autowired
    private Repository repository;

    @Autowired
    private RedisTemplate<String, Object> template;

    public Entity getTaskById(String id) {

        String key = "task_" + id;

        Entity cachedEntity = (Entity) template.opsForValue().get(key);

        if (cachedEntity != null) {
            System.out.println("Fetched from Redis Cache");
            return cachedEntity;
        }

        Entity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));




        template.opsForValue().set(key, entity, 05, TimeUnit.MINUTES);
//        template.setValueSerializer(new GenericJacksonJsonRedisSerializer());

        System.out.println("Fetched from DB");
        return entity;
    }
}