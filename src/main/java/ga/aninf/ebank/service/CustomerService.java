package ga.aninf.ebank.service;

import ga.aninf.ebank.dto.CustomerRequestDTO;
import ga.aninf.ebank.dto.CustomerResponseDTO;
import ga.aninf.ebank.dto.PageDTO;

import java.util.UUID;

public interface CustomerService {

    CustomerResponseDTO createCustomer(CustomerRequestDTO dto);

    CustomerResponseDTO updateCustomer(UUID id, CustomerRequestDTO dto);

    CustomerResponseDTO getCustomerById(UUID id);

    CustomerResponseDTO getCustomerByAccountNumber(String accountNumber);

    PageDTO<CustomerResponseDTO> getCustomers(String keyword, int page, int size);
}
