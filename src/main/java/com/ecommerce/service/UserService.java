package com.ecommerce.service;

import com.ecommerce.model.entity.User;
import com.ecommerce.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> search(String keyword) {
        return userRepository.searchByName(keyword == null ? "" : keyword);
    }

    public User get(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    @Transactional
    public User create(User user) {
        return userRepository.save(user);
    }

    @Transactional
    public User deactivate(Long id) {
        User user = get(id);
        user.setIsActive(false);
        return userRepository.save(user);
    }
}