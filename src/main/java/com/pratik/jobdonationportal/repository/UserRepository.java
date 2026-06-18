package com.pratik.jobdonationportal.repository;

import com.pratik.jobdonationportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}