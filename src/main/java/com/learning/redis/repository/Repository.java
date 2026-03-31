package com.learning.redis.repository;

import com.learning.redis.entity.Entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Entity, String> {
}
