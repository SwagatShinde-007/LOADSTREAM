package com.loadstream.backend.controller;

import com.loadstream.backend.model.Admin;
import com.loadstream.backend.model.AdminAuditLog;
import com.loadstream.backend.repository.AdminRepository;
import com.loadstream.backend.repository.AdminAuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime; // Added for timestamp
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private AdminAuditLogRepository auditRepository;

    @PostMapping("/signup")
    public ResponseEntity<String> registerAdmin(@RequestBody Admin admin) {
        // Ensure username is saved in lowercase for consistency
        admin.setUsername(admin.getUsername().toLowerCase());

        if (adminRepository.existsByUsername(admin.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists!");
        }

        Admin savedAdmin = adminRepository.save(admin);
        saveLog(savedAdmin, "ACCOUNT_CREATED", "New admin account registered: " + savedAdmin.getUsername());
        return ResponseEntity.ok("Admin account created successfully!");
    }

    @PostMapping("/signin")
    public ResponseEntity<String> loginAdmin(@RequestBody Admin loginRequest) {
        String searchName = (loginRequest.getUsername() != null) ? loginRequest.getUsername().toLowerCase().trim() : "";

        return adminRepository.findByUsername(searchName)
                .map(admin -> {
                    if (admin.getPassword().equals(loginRequest.getPassword())) {

                        // --- THE FIX IS HERE ---
                        // 1. Set the current timestamp for last_login
                        // admin.setLastLogin(LocalDateTime.now());

                        // 2. Save the admin back to the database to trigger the UPDATE
                        adminRepository.save(admin);

                        // 3. Save the historical log
                        saveLog(admin, "LOGIN", "Admin successfully logged into the dashboard.");

                        return ResponseEntity.ok("Login Successful");
                    }
                    return ResponseEntity.status(401).body("Invalid Password");
                })
                .orElse(ResponseEntity.status(404).body("Admin not found"));
    }

    @GetMapping("/logs")
    public ResponseEntity<List<AdminAuditLog>> getAllLogs() {
        return ResponseEntity.ok(auditRepository.findAll());
    }

    private void saveLog(Admin admin, String type, String desc) {
        AdminAuditLog log = new AdminAuditLog();
        log.setAdmin(admin);
        log.setActionType(type);
        log.setDescription(desc);
        log.setCreatedAt(LocalDateTime.now()); // Ensure logs have a timestamp too
        auditRepository.save(log);
    }
}