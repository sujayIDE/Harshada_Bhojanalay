package in.ashokit.service;

import in.ashokit.dto.CustomerRequestDTO;
import in.ashokit.dto.CustomerResponseDTO;
import in.ashokit.dto.FoodMenuResponseDTO;
import in.ashokit.entity.Customer;
import in.ashokit.exception.CustomerAlreadyExist;
import in.ashokit.exception.CustomerNotAvailable;
import in.ashokit.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO){
        boolean existsByCustomerEmail = customerRepository.existsByCustomerEmail(customerRequestDTO.customerEmail());
        if(existsByCustomerEmail)
        {
            throw new CustomerAlreadyExist("Customer already exist with this email id");
        }

        Customer customer=new Customer();
        customer.setCustomerName(customerRequestDTO.customerName());
        customer.setCustomerEmail(customerRequestDTO.customerEmail());
        customer.setCustomerPhone(customerRequestDTO.customerPhone());
        customer.setCustomerAddress(customerRequestDTO.customerAddress());
        customer.setPassword(customerRequestDTO.password());

        Customer saved = customerRepository.save(customer);

        return new CustomerResponseDTO(
                saved.getCustomerId(),
                saved.getCustomerName(),
                saved.getCustomerEmail(),
                saved.getCustomerPhone(),
                saved.getCustomerAddress()
        );
    }

    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO){
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotAvailable("Customer is not available"));

        customer.setCustomerName(customerRequestDTO.customerName());
        customer.setCustomerEmail(customerRequestDTO.customerEmail());
        customer.setCustomerAddress(customerRequestDTO.customerAddress());
        customer.setCustomerPhone(customerRequestDTO.customerPhone());
        customer.setPassword(customerRequestDTO.password());

        Customer updated = customerRepository.save(customer);

        return new CustomerResponseDTO(
                updated.getCustomerId(),
                updated.getCustomerName(),
                updated.getCustomerEmail(),
                updated.getCustomerPhone(),
                updated.getCustomerAddress()
        );
    }

    public List<CustomerResponseDTO> displayAllCustomers() {

        List<Customer> all = customerRepository.findAll();

        return all.stream()
                .map(customer -> new CustomerResponseDTO(
                        customer.getCustomerId(),
                        customer.getCustomerName(),
                        customer.getCustomerEmail(),
                        customer.getCustomerPhone(),
                        customer.getCustomerAddress()
                ))
                .toList();
    }

    public CustomerResponseDTO displayCustomerById(Long id)
    {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotAvailable("Customer is not available"));

        return new CustomerResponseDTO(
                customer.getCustomerId(),
                customer.getCustomerName(),
                customer.getCustomerEmail(),
                customer.getCustomerPhone(),
                customer.getCustomerAddress()
        );
    }

    public CustomerResponseDTO deleteCustomerById(Long id)
    {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotAvailable("Customer is not available"));
        customerRepository.deleteById(id);
        return new CustomerResponseDTO(
                customer.getCustomerId(),
                customer.getCustomerName(),
                customer.getCustomerEmail(),
                customer.getCustomerPhone(),
                customer.getCustomerAddress()
        );
    }
}
