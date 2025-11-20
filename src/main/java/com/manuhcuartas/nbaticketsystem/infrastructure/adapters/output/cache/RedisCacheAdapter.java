package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.cache;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.manuhcuartas.nbaticketsystem.domain.dto.SeatCacheDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@Slf4j
public class RedisCacheAdapter {

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    private static final String KEY_PREFIX = "seats:game:";

    public void saveSeats(Long gameId, List<SeatCacheDto> seats) {
        String key = KEY_PREFIX + gameId;
        try {
            log.debug("Attempting to serialize and save {} seats to Redis with key: {}", seats.size(), key);

            String json = objectMapper.writeValueAsString(seats);
            redisTemplate.opsForValue().set(key, json, 10, TimeUnit.MINUTES);

            log.debug("Successfully saved seats to Redis for gameId: {}", gameId);

        } catch (Exception e) {
            // We log the error but do not re-throw it, to prevent cache failures from breaking the application flow.
            log.error("Failed to save seats to Redis for gameId: {}", gameId, e);
        }
    }

    public List<SeatCacheDto> getSeats(Long gameId) {
        String key = KEY_PREFIX + gameId;
        log.debug("Attempting to fetch seats from Redis with key: {}", key);

        String json = redisTemplate.opsForValue().get(key);

        if (json == null) {
            log.info("Cache MISS for gameId: {}", gameId);
            return null;
        }

        try {
            List<SeatCacheDto> result = objectMapper.readValue(json, new TypeReference<List<SeatCacheDto>>() {
            });
            log.info("Cache HIT for gameId: {}. Retrieved {} seats.", gameId, result.size());
            return result;

        } catch (JsonProcessingException e) {
            log.error("Error deserializing JSON from Redis for gameId: {}", gameId, e);
            // Return null so the service falls back to the database
            return null;
        }
    }

    public void invalidate(Long gameId) {
        log.info("Invalidating cache for gameId: {}", gameId);
        redisTemplate.delete(KEY_PREFIX + gameId);
    }
}