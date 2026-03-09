package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}