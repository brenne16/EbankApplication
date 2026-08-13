package ga.aninf.ebank.repository;

import ga.aninf.ebank.entity.Account;
import ga.aninf.ebank.entity.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface OperationRepository extends JpaRepository<Operation, UUID> {
    Optional<Operation> findByReference(String reference);

    @Query("select op from Operation op where op.account.id =:id")
    Page<Operation> findByAccountId(@Param("id") UUID accountId, Pageable pageable);

    boolean existsByReference(String reference);
}
