package com.jfb.restaurantops.user.domain.model;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.model.BaseEntity;
import com.jfb.restaurantops.user.domain.enums.Role;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_id", nullable = false)
    private Long companyId;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 150, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Role role;

    @Column(nullable = false)
    private boolean active;

    private User(Long companyId, String name, String email, String passwordHash, Role role) {
        validateCompanyId(companyId);
        validateName(name);
        validateEmail(email);
        validatePasswordHash(passwordHash);
        validateRole(role);

        this.companyId = companyId;
        this.name = name.trim();
        this.email = email.trim().toLowerCase();
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = true;
    }

    public static User create(Long companyId, String name, String email, String passwordHash, Role role) {
        return new User(companyId, name, email, passwordHash, role);
    }

    public void deactivate() {
        this.active = false;
    }

    private void validateCompanyId(Long companyId) {
        if (companyId == null) throw new BusinessException("Company id is required.");
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) throw new BusinessException("User name is required.");
    }

    private void validateEmail(String email) {
        if (email == null || email.isBlank()) throw new BusinessException("User email is required.");
    }

    private void validatePasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) throw new BusinessException("Password hash is required.");
    }

    private void validateRole(Role role) {
        if (role == null) throw new BusinessException("User role is required.");
    }
}