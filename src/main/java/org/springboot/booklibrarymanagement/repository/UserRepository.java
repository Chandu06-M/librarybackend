package org.springboot.booklibrarymanagement.repository;

import org.springboot.booklibrarymanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
