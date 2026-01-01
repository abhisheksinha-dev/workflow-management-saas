package com.abhishek.workflow.config;

import com.abhishek.workflow.entity.PlatformUser;
import com.abhishek.workflow.repository.PlatformUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class PlatformUserSeeder implements CommandLineRunner {

    private final PlatformUserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        String phoneNumber = "8252771180";

        if (userRepository.findByPhoneNumber(phoneNumber).isEmpty()){
            PlatformUser user = PlatformUser.builder()
                    .phoneNumber("8252771180")
                    .email("abhishek@gmail.com")
                    .status("ACTIVE")
                    .passwordHash("CHANGE_ME_LATER")
                    .createdAt(LocalDateTime.now())
                    .build();

            userRepository.save(user);
        }
    }
}
