package com.wanderaTech.admin_service.Repository;

import com.wanderaTech.admin_service.Model.Admin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(@Email @NotBlank(message = "email required") String email);

    Optional<Admin> findByAdminId(String adminId);
}
