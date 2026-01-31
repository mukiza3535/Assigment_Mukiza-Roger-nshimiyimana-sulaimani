package com.uok.multi_tier_caching.service;

import com.uok.multi_tier_caching.entity.User;
import com.uok.multi_tier_caching.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // DATABASE + REDIS CACHE
    @Cacheable(value = "users", key = "#id")
    public User getUserById(Long id) {
        simulateSlowDatabase();
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    // CACHE INVALIDATION
    @CacheEvict(value = "users", key = "#id")
    public User updateUser(Long id, User updated) {
        User user = userRepository.findById(id).orElseThrow();
        user.setName(updated.getName());
        user.setEmail(updated.getEmail());
        return userRepository.save(user);
    }

    private void simulateSlowDatabase() {
        try {
            Thread.sleep(200); // simulate latency
        } catch (InterruptedException ignored) {}
    }
}
