package com.abhishek.workflow.config;

import com.abhishek.workflow.entity.Role;
import com.abhishek.workflow.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {

        List<String> roles = List.of("ADMIN", "MANAGER", "USER");

        for (String roleName : roles){
            roleRepository.findByName(roleName)
                    .orElseGet(() -> roleRepository.save(
                            Role.builder().name(roleName).build())
                    );
        }
    }
}
