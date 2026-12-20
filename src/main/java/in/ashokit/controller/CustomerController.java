package in.ashokit.controller;

import in.ashokit.dto.CustomerRequestDTO;
import in.ashokit.dto.CustomerResponseDTO;
import in.ashokit.dto.LoginRequestDTO;
import in.ashokit.dto.LoginResponseDTO;
import in.ashokit.entity.TiffinSubscription;
import in.ashokit.service.CustomerAuthService;
import in.ashokit.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerAuthService customerAuthService;

    @PostMapping("/saveCustomer")
    public ResponseEntity<CustomerResponseDTO> saveCustomer(@RequestBody CustomerRequestDTO customerRequestDTO)
    {
        CustomerResponseDTO customerResponseDTO = customerService.createCustomer(customerRequestDTO);
        return new ResponseEntity<>(customerResponseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/updateCustomer/{id}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(@PathVariable Long id,@RequestBody CustomerRequestDTO customerRequestDTO)
    {
        CustomerResponseDTO customerResponseDTO = customerService.updateCustomer(id, customerRequestDTO);
        return new ResponseEntity<>(customerResponseDTO,HttpStatus.OK);
    }

    @GetMapping("/displayAllCustomer")
    public ResponseEntity<List<CustomerResponseDTO>> displayAllCustomer()
    {
        List<CustomerResponseDTO> customerResponseDTOS = customerService.displayAllCustomers();
        return new ResponseEntity<>(customerResponseDTOS,HttpStatus.OK);
    }

    @GetMapping("/displayCustomerById/{id}")
    public ResponseEntity<CustomerResponseDTO> displayCustomerById(@PathVariable Long id){
        CustomerResponseDTO customerResponseDTO = customerService.displayCustomerById(id);
        return new ResponseEntity<>(customerResponseDTO,HttpStatus.OK);
    }

    @DeleteMapping("/deleteCustomerById/{id}")
    public ResponseEntity<CustomerResponseDTO> deleteCustomerById(@PathVariable Long id)
    {
        CustomerResponseDTO customerResponseDTO = customerService.deleteCustomerById(id);
        return new ResponseEntity<>(customerResponseDTO,HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO requestDTO) {

        LoginResponseDTO response =
                customerAuthService.login(requestDTO);

        return ResponseEntity.ok(response);
    }

}
