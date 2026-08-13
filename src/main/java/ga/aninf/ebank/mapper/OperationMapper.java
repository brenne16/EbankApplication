package ga.aninf.ebank.mapper;

import ga.aninf.ebank.dto.AbstractAuditResponseDTO;
import ga.aninf.ebank.dto.OperationRequestDTO;
import ga.aninf.ebank.dto.OperationResponseDTO;
import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.entity.Operation;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Objects;

public class OperationMapper {

    private OperationMapper() {
        super();
    }

    public static @NonNull Operation fromOperationRequestDTO(final @NonNull OperationRequestDTO dto) {
        final Operation operation = new Operation();
        operation.setAmount(dto.amount());
        operation.setCurrency(dto.currency());
        operation.setType(dto.type());
        return operation;
    }
    
    public static @NonNull OperationResponseDTO fromOperation(final @NonNull Operation operation) {
        final AbstractAuditResponseDTO audit = new AbstractAuditResponseDTO(
                operation.getCreateBy(),
                operation.getCreatedDate(),
                operation.getLastModifiedBy(),
                operation.getLastModifiedDate()
        );
        return new OperationResponseDTO(
                operation.getId(),
                operation.getReference(),
                operation.getAmount(),
                operation.getCurrency(),
                operation.getAccount().getId(),
                operation.getType(),
                audit
        );
    }

    public static List<OperationResponseDTO> fromOperations(final @NonNull List<Operation> operations) {
        return operations.stream().filter(Objects::nonNull).map(OperationMapper::fromOperation).toList();
    }

    @Contract("_ -> new")
    public static @NonNull PageDTO<OperationResponseDTO> fromOperations(final Page<Operation> operations) {
        return new PageDTO<>(operations, fromOperations(operations.getContent()));
    }


}
