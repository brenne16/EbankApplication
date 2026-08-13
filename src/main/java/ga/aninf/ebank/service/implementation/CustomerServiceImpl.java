package ga.aninf.ebank.service.implementation;

import ga.aninf.ebank.dto.CustomerRequestDTO;
import ga.aninf.ebank.dto.CustomerResponseDTO;
import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.entity.Customer;
import ga.aninf.ebank.exception.ResourceNotFoundException;
import ga.aninf.ebank.mapper.CustomerMapper;
import ga.aninf.ebank.repository.CustomerRepository;
import ga.aninf.ebank.service.CustomerService;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {
    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponseDTO createCustomer(@NonNull CustomerRequestDTO dto) {
        log.debug("In createCustomer()");
        if(customerRepository.existsByEmail(dto.email())){
            throw new ResourceNotFoundException("Customer with email " + dto.email() + " already exists");
        }
        Customer customer = CustomerMapper.fromCustomerRequestDTO(dto);
        Customer createdCustomer = customerRepository.save(customer);
        log.debug("Created Customer with id {}", createdCustomer.getId());
        return CustomerMapper.fromCustomer(createdCustomer);
    }

    @Override
    public CustomerResponseDTO updateCustomer(UUID id, @NonNull CustomerRequestDTO dto) {
        log.debug("In updateCustomer()");
        Customer customer = findCustomerById(id);
        if(!customer.getEmail().equals(dto.email()) && customerRepository.existsByEmail(dto.email())){
            throw new ResourceNotFoundException("Customer with email " + dto.email() + " already exists");
        }
        customer.setFirstname(dto.firstname());
        customer.setLastname(dto.lastname());
        customer.setPlaceOfBirth(dto.placeOfBirth());
        customer.setDateOfBirth(dto.dateOfBirth());
        customer.setGender(dto.gender());
        customer.setNationality(dto.nationality());
        customer.setEmail(dto.email());
        Customer updatedCustomer = customerRepository.save(customer);
        log.debug("Updated Customer with id {}", updatedCustomer.getId());
        return CustomerMapper.fromCustomer(updatedCustomer);
    }

    @Override
    public CustomerResponseDTO getCustomerById(UUID id) {
        log.debug("In getCustomerById()");
        Customer customer = findCustomerById(id);
        log.debug("Customer with id {} found",id);
        return CustomerMapper.fromCustomer(customer);
    }

    @Override
    public CustomerResponseDTO getCustomerByAccountNumber(String accountNumber) {
        log.debug("In getCustomerByAccountId()");
        Customer customer = customerRepository.findByAccountNumber(accountNumber)
                .orElseThrow( () -> new ResourceNotFoundException("Customer with account number " + accountNumber + " not found"));
        log.debug("Customer with account number {} found",accountNumber);
        return CustomerMapper.fromCustomer(customer);
    }

    @Override
    public PageDTO<CustomerResponseDTO> getCustomers(String keyword, int page, int size) {
        log.debug("In getCustomers()");
        Pageable pageable = PageRequest.of(page, size);
        Page<Customer> customers;
        if(keyword==null || keyword.isBlank()){
            customers = customerRepository.findAll(pageable);
        }else{
            customers = customerRepository.searchByKeyword(keyword, pageable);
        }
        log.debug("Customers with keyword {} found",keyword);
        return CustomerMapper.fromCustomers(customers);
    }

    private Customer findCustomerById(UUID id) {
        log.debug("In findCustomerById()");
        return customerRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Customer with id: " + id + " not found")
        );
    }
}
