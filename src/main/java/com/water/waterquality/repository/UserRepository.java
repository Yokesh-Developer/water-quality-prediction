package com.water.waterquality.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.water.waterquality.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}
