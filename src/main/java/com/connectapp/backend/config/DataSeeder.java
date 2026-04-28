package com.connectapp.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.connectapp.backend.model.Role;
import com.connectapp.backend.model.User;
import com.connectapp.backend.repository.DonationRepository;
import com.connectapp.backend.repository.DriveRepository;
import com.connectapp.backend.repository.RecipientRequestRepository;
import com.connectapp.backend.repository.ShipmentRepository;
import com.connectapp.backend.repository.UserRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DriveRepository driveRepository;
    private final DonationRepository donationRepository;
    private final RecipientRequestRepository recipientRequestRepository;
    private final ShipmentRepository shipmentRepository;

    public DataSeeder(
            UserRepository userRepository,
            DriveRepository driveRepository,
            DonationRepository donationRepository,
            RecipientRequestRepository recipientRequestRepository,
            ShipmentRepository shipmentRepository) {
        this.userRepository = userRepository;
        this.driveRepository = driveRepository;
        this.donationRepository = donationRepository;
        this.recipientRequestRepository = recipientRequestRepository;
        this.shipmentRepository = shipmentRepository;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedDomainData();
    }

    private void seedUsers() {
        createUserIfMissing("Admin User", "admin@connectapp.com", "admin123", Role.ADMIN);
        createUserIfMissing("Demo Donor", "donor@connectapp.com", "donor123", Role.DONOR);
        createUserIfMissing("Demo Recipient", "recipient@connectapp.com", "recipient123", Role.RECIPIENT);
        createUserIfMissing("Demo Logistics", "logistics@connectapp.com", "logistics123", Role.LOGISTICS);
    }

    private void createUserIfMissing(String name, String email, String password, Role role) {
        if (userRepository.findByEmail(email).isPresent()) {
            return;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
        userRepository.save(user);
    }

    private void seedDomainData() {
        driveRepository.deleteByCreatedByEmailAndTitle("admin@connectapp.com", "Weekend Food Collection");
        donationRepository.deleteByCreatedByEmailAndTitle("donor@connectapp.com", "Rice Bags");
        recipientRequestRepository.deleteByCreatedByEmailAndTitle("recipient@connectapp.com", "Blankets Needed");
        shipmentRepository.deleteByCreatedByEmailAndTitle("logistics@connectapp.com", "SHIP-1001");
    }
}
