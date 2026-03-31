package com.learning.redis.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {

        // To create a redis template
        RedisTemplate<String, Object> template = new RedisTemplate<>();

        // whatever the key is it should be in string format
        template.setKeySerializer(new StringRedisSerializer());
        // whatever the hash key is it should be in string format
        template.setHashKeySerializer(new StringRedisSerializer());

        // Object mapper to serialize and deserialize the object, so it is stored in
        // json format in redis
        // Without this, the object will be stored in binary format//
        // Object mapper is used to convert the object to json format and vice versa
        ObjectMapper objectMapper = new ObjectMapper();

        // registering the java time module to handle the date and time objects
        objectMapper.registerModule(new JavaTimeModule());

        // disabling the write dates as timestamps feature
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // activating the default typing to handle the object serialization
        objectMapper.activateDefaultTyping(
                objectMapper.getPolymorphicTypeValidator(),
                ObjectMapper.DefaultTyping.NON_FINAL);

        Jackson2JsonRedisSerializer<Object> jsonSerializer = new Jackson2JsonRedisSerializer<>(objectMapper,
                Object.class);
        template.setDefaultSerializer(jsonSerializer);
        template.setValueSerializer(jsonSerializer);
        template.setHashValueSerializer(jsonSerializer);

        template.setConnectionFactory(redisConnectionFactory);
        template.afterPropertiesSet();
        return template;
    }

}
