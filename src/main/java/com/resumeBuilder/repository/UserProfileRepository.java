package com.resumeBuilder.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.resumeBuilder.entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    UserProfile findByEmail(String email);
}

