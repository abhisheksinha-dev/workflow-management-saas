package com.abhishek.workflow.repository;

import com.abhishek.workflow.entity.PlatformUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlatformUserRepository extends JpaRepository<PlatformUser, UUID> {

    Optional<PlatformUser> findByPhoneNumber(String phoneNumber);

    Optional<PlatformUser> findByEmail(String email);
}
