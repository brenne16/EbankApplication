package ga.aninf.ebank.repository;

import ga.aninf.ebank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {

    @Query("select a from Account a where a.number =:nums")
    Optional<Account> findByNumber(@Param("nums") String number);

    boolean existsByNumber(String number);

    @Query("select a from Account a where a.customer.id =:cid")
    Optional<Account> findByCustomerId(@Param("cid") UUID customerId);
}
