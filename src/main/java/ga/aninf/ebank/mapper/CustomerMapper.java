package ga.aninf.ebank.mapper;

import ga.aninf.ebank.dto.AbstractAuditResponseDTO;
import ga.aninf.ebank.dto.CustomerRequestDTO;
import ga.aninf.ebank.dto.CustomerResponseDTO;
import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.entity.Customer;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class CustomerMapper {


    private CustomerMapper() {
        super();
    }

    public static @NonNull Customer fromCustomerRequestDTO(final @NonNull CustomerRequestDTO dto) {
        final Customer customer = new Customer();
        customer.setFirstname(dto.firstname());
        customer.setLastname(dto.lastname());
        customer.setNationality(dto.nationality());
        customer.setPlaceOfBirth(dto.placeOfBirth());
        customer.setDateOfBirth(dto.dateOfBirth());
        customer.setGender(dto.gender());
        customer.setEmail(dto.email());
        return customer;
    }

    public static @NonNull CustomerResponseDTO fromCustomer(final @NonNull Customer customer) {
        final AbstractAuditResponseDTO audit = new AbstractAuditResponseDTO(
                customer.getCreateBy(),
                customer.getCreatedDate(),
                customer.getLastModifiedBy(),
                customer.getLastModifiedDate()
        );
        UUID accountId = null;
        if(customer.getAccount() != null) {
            accountId = customer.getAccount().getId();
        }
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getFirstname(),
                customer.getLastname(),
                customer.getDateOfBirth(),
                customer.getPlaceOfBirth(),
                customer.getNationality(),
                customer.getEmail(),
                customer.getGender(),
                accountId,
                audit
        );
    }


    public static List<CustomerResponseDTO> fromCustomers(final @NonNull List<Customer> customers) {
        return customers.stream().filter(Objects::nonNull).map(CustomerMapper::fromCustomer).toList();
    }


    @Contract("_ -> new")
    public static @NonNull PageDTO<CustomerResponseDTO> fromCustomers(final @NonNull Page<Customer> customers) {
        return new PageDTO<>(customers, fromCustomers(customers.getContent()));
    }

}
