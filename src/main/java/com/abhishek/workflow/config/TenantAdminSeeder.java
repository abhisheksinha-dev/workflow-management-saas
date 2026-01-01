package com.abhishek.workflow.config;

import com.abhishek.workflow.entity.Organization;
import com.abhishek.workflow.entity.Role;
import com.abhishek.workflow.entity.User;
import com.abhishek.workflow.entity.UserRole;
import com.abhishek.workflow.repository.OrganizationRepository;
import com.abhishek.workflow.repository.RoleRepository;
import com.abhishek.workflow.repository.UserRepository;
import com.abhishek.workflow.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class TenantAdminSeeder implements CommandLineRunner {

    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;

    @Override
    public void run(String... args) throws Exception {

        String orgCode = "default-org";
        String adminEmail = "admin@default.com";

        Organization organization = organizationRepository.findByCode(orgCode)
                .orElseThrow(() -> new IllegalStateException("Organization not found"));

        if (userRepository.findByEmailAndOrganizationId(adminEmail, organization.getId()).isPresent()){
            return;
        }

        User adminUser = User.builder()
                .organizationId(organization.getId())
                .email(adminEmail)
                .phoneNumber("9693860603")
                .passwordHash("CHANGE_ME_LATER")
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(adminUser);

        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseThrow(() -> new IllegalStateException("ADMIN role not found"));

        userRoleRepository.save(
                UserRole.builder()
                        .userId(adminUser.getId())
                        .roleId(adminRole.getId())
                        .build()
        );
    }
}
