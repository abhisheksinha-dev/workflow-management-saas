package com.abhishek.workflow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "organizations",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "code")
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    /** stable tenant/organization identifier (slug/key) -->
     * no need of uniqueConstraints above in @Table if already we are doing "unique = true" and vice versa**/
    @Column(nullable = false, unique = true)
    private String code;

    /** ACTIVE/ INACTIVE/ SUSPENDED **/
    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private UUID createdByPlatformUserId;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
