package com.michomakeup_backend.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.michomakeup_backend.games.collaborative_drawing.model.CollaborativeDrawingSession;
import com.michomakeup_backend.games.fast_drawing.dto.GameResponse;
import com.michomakeup_backend.games.fast_drawing.model.GameSession;
import com.michomakeup_backend.room.model.Room;
import com.michomakeup_backend.user.model.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfiguration {

    @Bean
    public LettuceConnectionFactory redisConnectionFactory() {
        return new LettuceConnectionFactory();
    }

    private <T> RedisTemplate<String, T> createRedisTemplate(Class<T> clazz) {
        RedisTemplate<String, T> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory());
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());
        return template;
    }

    @Bean
    public RedisTemplate<String, Room> roomRedisTemplate() {
        return createRedisTemplate(Room.class);
    }

    @Bean
    public RedisTemplate<String, User> userRedisTemplate() {
        return createRedisTemplate(User.class);
    }

    @Bean
    public RedisTemplate<String, GameSession> gameRedisTemplate() {
        return createRedisTemplate(GameSession.class);
    }

    @Bean
    public RedisTemplate<String, String> drawingRedisTemplate() {
        return createRedisTemplate(String.class);
    }

    @Bean
    public RedisTemplate<String, GameResponse> gameResponseRedisTemplate() {
        return createRedisTemplate(GameResponse.class);
    }

    //    @Bean
//    public RedisTemplate<String, CollaborativeDrawingSession> collaborativeDrawingRedisTemplate() {
//        return createRedisTemplate(CollaborativeDrawingSession.class);
//    }
    @Bean
    public RedisTemplate<String, CollaborativeDrawingSession> collaborativeDrawingRedisTemplate() {
        RedisTemplate<String, CollaborativeDrawingSession> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory());
        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        GenericJackson2JsonRedisSerializer serializer = new GenericJackson2JsonRedisSerializer(mapper);
        template.setValueSerializer(serializer);
        template.setHashValueSerializer(serializer);

        template.afterPropertiesSet();
        return template;
    }

}
