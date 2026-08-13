package ga.aninf.ebank.repository;

import ga.aninf.ebank.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    @Query("select c from Customer c where c.account.number =: nums")
    Optional<Customer> findByAccountNumber(@Param("nums") String accountNumber);

    @Query("SELECT c FROM Customer c WHERE " +
            "LOWER(c.firstname) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(c.lastname) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(CONCAT(c.firstname, ' ', c.lastname)) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(CONCAT(c.lastname, ' ', c.firstname)) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Customer> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    boolean existsByEmail(String email);
}
