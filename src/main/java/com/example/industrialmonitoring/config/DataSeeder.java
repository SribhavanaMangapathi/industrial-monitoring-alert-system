package com.example.industrialmonitoring.config;

import com.example.industrialmonitoring.domain.AppUser;
import com.example.industrialmonitoring.domain.Equipment;
import com.example.industrialmonitoring.domain.EquipmentStatus;
import com.example.industrialmonitoring.domain.UserRole;
import com.example.industrialmonitoring.repository.AppUserRepository;
import com.example.industrialmonitoring.repository.EquipmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedEquipment(EquipmentRepository equipmentRepository) {
        return args -> {
            if (equipmentRepository.count() > 0) {
                return;
            }

            equipmentRepository.save(createEquipment("PUMP-101", "Pump-101", "Pump", "Plant 1 - Section A", EquipmentStatus.ACTIVE));
            equipmentRepository.save(createEquipment("BOILER-202", "Boiler-202", "Boiler", "Plant 1 - Section B", EquipmentStatus.MAINTENANCE));
            equipmentRepository.save(createEquipment("COMP-303", "Compressor-303", "Compressor", "Plant 2 - Section C", EquipmentStatus.ACTIVE));
        };
    }

    @Bean
    CommandLineRunner seedUsers(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (appUserRepository.count() > 0) {
                return;
            }

            appUserRepository.save(createUser("admin", "admin123", UserRole.ADMIN, "admin@industrial-monitoring.local", passwordEncoder));
            appUserRepository.save(createUser("operator", "operator123", UserRole.OPERATOR, "operator@industrial-monitoring.local", passwordEncoder));
        };
    }

    private Equipment createEquipment(String equipmentId, String name, String type, String location, EquipmentStatus status) {
        Equipment equipment = new Equipment();
        equipment.setEquipmentId(equipmentId);
        equipment.setEquipmentName(name);
        equipment.setEquipmentType(type);
        equipment.setLocation(location);
        equipment.setStatus(status);
        return equipment;
    }

    private AppUser createUser(String username, String rawPassword, UserRole role, String email, PasswordEncoder passwordEncoder) {
        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        user.setEmail(email);
        return user;
    }
}
