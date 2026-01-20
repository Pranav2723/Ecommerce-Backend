package com.ecommerce.repository;

import com.ecommerce.model.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    @Query("SELECT u FROM User u WHERE lower(u.fullName) LIKE lower(concat('%', :keyword, '%'))")
    java.util.List<User> searchByName(@Param("keyword") String keyword);
}