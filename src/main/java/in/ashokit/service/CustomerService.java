
package in.ashokit.service;

import in.ashokit.dto.CustomerRequestDTO;
import in.ashokit.dto.CustomerResponseDTO;
import in.ashokit.entity.Customer;
import in.ashokit.exception.CustomerAlreadyExist;
import in.ashokit.exception.CustomerNotAvailable;
import in.ashokit.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Create Customer
    public CustomerResponseDTO createCustomer(
            CustomerRequestDTO customerRequestDTO) {

        boolean existsByCustomerEmail =
                customerRepository.existsByCustomerEmail(
                        customerRequestDTO.customerEmail()
                );

        if (existsByCustomerEmail) {
            throw new CustomerAlreadyExist(
                    "Customer already exist with this email id"
            );
        }

        Customer customer = new Customer();

        customer.setCustomerName(customerRequestDTO.customerName());
        customer.setCustomerEmail(customerRequestDTO.customerEmail());
        customer.setCustomerPhone(customerRequestDTO.customerPhone());

        customer.setDeliveryAddress(customerRequestDTO.deliveryAddress());
        customer.setOfficeName(customerRequestDTO.officeName());
        customer.setFloorOrDepartment(
                customerRequestDTO.floorOrDepartment()
        );
        customer.setDeliveryInstructions(
                customerRequestDTO.deliveryInstructions()
        );

        // Encrypt password using BCrypt
        customer.setPassword(
                passwordEncoder.encode(customerRequestDTO.password())
        );

        Customer saved = customerRepository.save(customer);

        return mapToResponseDTO(saved);
    }

    // Update Customer
    public CustomerResponseDTO updateCustomer(
            Long id, CustomerRequestDTO customerRequestDTO) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotAvailable(
                                "Customer is not available"
                        ));

        customer.setCustomerName(customerRequestDTO.customerName());
        customer.setCustomerEmail(customerRequestDTO.customerEmail());
        customer.setCustomerPhone(customerRequestDTO.customerPhone());

        customer.setDeliveryAddress(customerRequestDTO.deliveryAddress());
        customer.setOfficeName(customerRequestDTO.officeName());
        customer.setFloorOrDepartment(
                customerRequestDTO.floorOrDepartment()
        );
        customer.setDeliveryInstructions(
                customerRequestDTO.deliveryInstructions()
        );

        // Update password only when a new password is provided
        if (customerRequestDTO.password() != null
                && !customerRequestDTO.password().isBlank()) {

            customer.setPassword(
                    passwordEncoder.encode(
                            customerRequestDTO.password()
                    )
            );
        }

        Customer updated = customerRepository.save(customer);

        return mapToResponseDTO(updated);
    }

    // Display All Customers
    public List<CustomerResponseDTO> displayAllCustomers() {

        List<Customer> all = customerRepository.findAll();

        return all.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    // Display Customer By ID
    public CustomerResponseDTO displayCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotAvailable(
                                "Customer is not available"
                        ));

        return mapToResponseDTO(customer);
    }

    // Delete Customer By ID
    public CustomerResponseDTO deleteCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotAvailable(
                                "Customer is not available"
                        ));

        CustomerResponseDTO response = mapToResponseDTO(customer);

        customerRepository.deleteById(id);

        return response;
    }

    // Common mapping method
    private CustomerResponseDTO mapToResponseDTO(Customer customer) {

        return new CustomerResponseDTO(
                customer.getCustomerId(),
                customer.getCustomerName(),
                customer.getCustomerEmail(),
                customer.getCustomerPhone(),
                customer.getDeliveryAddress(),
                customer.getOfficeName(),
                customer.getFloorOrDepartment(),
                customer.getDeliveryInstructions()
        );
    }
}
