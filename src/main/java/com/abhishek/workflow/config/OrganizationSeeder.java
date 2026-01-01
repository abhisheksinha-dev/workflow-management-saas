package com.abhishek.workflow.config;

import com.abhishek.workflow.entity.Organization;
import com.abhishek.workflow.entity.PlatformUser;
import com.abhishek.workflow.repository.OrganizationRepository;
import com.abhishek.workflow.repository.PlatformUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class OrganizationSeeder implements CommandLineRunner {

    private final OrganizationRepository organizationRepository;
    private final PlatformUserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        String orgCode = "default-org";
        String superAdminPhone = "8252771180";

        if (organizationRepository.findByCode(orgCode).isPresent()){
            return;
        }

        PlatformUser platformUser = userRepository.findByPhoneNumber(superAdminPhone)
                .orElseThrow(() -> new IllegalStateException("Platform Super-Admin not found"));

        Organization organization = Organization.builder()
                .name("Default Organization")
                .code(orgCode)
                .status("ACTIVE")
                .createdByPlatformUserId(platformUser.getId())
                .createdAt(LocalDateTime.now())
                .build();

        organizationRepository.save(organization);
    }
}
