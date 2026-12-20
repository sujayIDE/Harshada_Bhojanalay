
package in.ashokit.service;

import in.ashokit.dto.AdminRequestDTO;
import in.ashokit.dto.AdminResponseDTO;
import in.ashokit.entity.Admin;
import in.ashokit.exception.CustomerAlreadyExist;
import in.ashokit.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register Admin
    public AdminResponseDTO createAdmin(AdminRequestDTO requestDTO) {

        boolean exists = adminRepository.existsByAdminEmail(
                requestDTO.adminEmail()
        );

        if (exists) {
            throw new CustomerAlreadyExist(
                    "Admin already exists with this email"
            );
        }

        Admin admin = new Admin();

        admin.setAdminName(requestDTO.adminName());
        admin.setAdminEmail(requestDTO.adminEmail());

        // Encrypt admin password
        admin.setPassword(
                passwordEncoder.encode(requestDTO.password())
        );

        Admin savedAdmin = adminRepository.save(admin);

        return mapToResponseDTO(savedAdmin);
    }

    // Convert Entity to Response DTO
    private AdminResponseDTO mapToResponseDTO(Admin admin) {

        return new AdminResponseDTO(
                admin.getAdminId(),
                admin.getAdminName(),
                admin.getAdminEmail()
        );
    }
}
