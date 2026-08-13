package ga.aninf.ebank.service.implementation;

import ga.aninf.ebank.dto.OperationRequestDTO;
import ga.aninf.ebank.dto.OperationResponseDTO;
import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.entity.Account;
import ga.aninf.ebank.entity.Operation;
import ga.aninf.ebank.enums.AccountStatus;
import ga.aninf.ebank.exception.InsufficientBalanceException;
import ga.aninf.ebank.exception.ResourceNotFoundException;
import ga.aninf.ebank.mapper.OperationMapper;
import ga.aninf.ebank.repository.AccountRepository;
import ga.aninf.ebank.repository.OperationRepository;
import ga.aninf.ebank.service.OperationService;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class OperationServiceImpl implements OperationService {
    private static final Logger log = LoggerFactory.getLogger(OperationServiceImpl.class);

    private static final int MAX_REFERENCE_ATTEMPTS = 10;
    private final OperationRepository operationRepository;
    private final AccountRepository accountRepository;

    public OperationServiceImpl(OperationRepository operationRepository, AccountRepository accountRepository) {
        this.operationRepository = operationRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public OperationResponseDTO createOperation(@NonNull OperationRequestDTO dto) {
        log.debug("In createOperation()");
        Account account = accountRepository.findById(dto.accountId()).orElseThrow(() -> new ResourceNotFoundException("Account with id: " + dto.accountId() + " not found"));

        if (account.getStatus() == AccountStatus.DEACTIVATED) {
            throw new IllegalStateException("Account with id: " + account.getId() + " is deactivated");
        }

        Operation operation = OperationMapper.fromOperationRequestDTO(dto);
        
        if (operation.getAmount() == null || operation.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Operation amount must be strictly positive");
        }
        
        if (operation.getCurrency() != account.getCurrency()) {
            throw new IllegalArgumentException("Operation currency " + operation.getCurrency()
                    + " does not match account currency " + account.getCurrency());
        }
        
        BigDecimal newBalance = getNewBalance(operation, account);

        account.setBalance(newBalance);
        operation.setReference(generateReference(1));
        operation.setAccount(account);

        Operation savedOperation = operationRepository.save(operation);
        accountRepository.save(account);

        log.debug("Created operation with id: {} on account: {}", savedOperation.getId(), account.getId());
        return OperationMapper.fromOperation(savedOperation);
    }

    @Transactional(readOnly = true)
    @Override
    public OperationResponseDTO getOperationById(UUID id) {
        log.info("In getOperationById()");
        Operation operation = operationRepository.findById(id)
                .orElseThrow( () -> new ResourceNotFoundException("Operation not found"));
        log.debug("operation with id {} found", id);
        return OperationMapper.fromOperation(operation);
    }

    @Override
    @Transactional(readOnly = true)
    public OperationResponseDTO getOperationByReference(String reference) {
        log.info("In getOperationByReference()");
        Operation operation = operationRepository.findByReference(reference)
                .orElseThrow( () -> new ResourceNotFoundException("Operation not found"));
        log.debug("operation with reference {} found", reference);
        return OperationMapper.fromOperation(operation);
    }

    @Override
    @Transactional(readOnly = true)
    public PageDTO<OperationResponseDTO> getOperations(UUID accountId, int page, int size) {
        log.info("In getOperations()");
        Pageable pageable = PageRequest.of(page, size);
        Page<Operation> operations = operationRepository.findByAccountId(accountId,pageable);
        log.debug("operations with accountId {} found", accountId);
        return OperationMapper.fromOperations(operations);
    }

    
    private @NonNull String generateReference(int attempt) {
        log.debug("In generateReference() - tentative {}/{}", attempt, MAX_REFERENCE_ATTEMPTS);
        String reference = "OP-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
        if (operationRepository.existsByReference(reference)) {
            if (attempt >= MAX_REFERENCE_ATTEMPTS) {
                throw new IllegalStateException("Impossible de générer une référence unique après " + MAX_REFERENCE_ATTEMPTS + " tentatives");
            }
            return generateReference(attempt + 1);
        }
        return reference;
    }

    private static BigDecimal getNewBalance(@NonNull Operation operation, Account account) {
        BigDecimal newBalance;
        switch (operation.getType()) {
            case CREDIT -> newBalance = account.getBalance().add(operation.getAmount());
            case DEBIT -> {
                if (account.getBalance().compareTo(operation.getAmount()) < 0) {
                    throw new InsufficientBalanceException("Insufficient balance on account with id: " + account.getId());
                }
                newBalance = account.getBalance().subtract(operation.getAmount());
            }
            default -> throw new IllegalArgumentException("Unsupported operation type: " + operation.getType());
        }
        return newBalance;
    }
}
