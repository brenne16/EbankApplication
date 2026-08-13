package ga.aninf.ebank.service.implementation;

import ga.aninf.ebank.dto.AccountRequestDTO;
import ga.aninf.ebank.dto.AccountResponseDTO;
import ga.aninf.ebank.entity.Account;
import ga.aninf.ebank.entity.Customer;
import ga.aninf.ebank.enums.AccountStatus;
import ga.aninf.ebank.exception.ResourceAlreadyExistException;
import ga.aninf.ebank.exception.ResourceNotFoundException;
import ga.aninf.ebank.mapper.AccountMapper;
import ga.aninf.ebank.repository.AccountRepository;
import ga.aninf.ebank.repository.CustomerRepository;
import ga.aninf.ebank.service.AccountService;
import ga.aninf.ebank.util.AccountNumberGenerator;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {
    private static final Logger log = LoggerFactory.getLogger(AccountServiceImpl.class);

    private static final int MAX_ATTEMPTS = 10;
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountNumberGenerator accountNumberGenerator;

    public AccountServiceImpl(AccountRepository accountRepository, CustomerRepository customerRepository, AccountNumberGenerator accountNumberGenerator) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.accountNumberGenerator = accountNumberGenerator;
    }


    @Override
    @Transactional
    public AccountResponseDTO createAccount(@NonNull AccountRequestDTO dto) {
        log.debug("In createAccount()");
        Customer customer = findCustomerById(dto.customerId());
        if (customer.getAccount() != null) {
            throw new ResourceAlreadyExistException("Customer with id: " + dto.customerId() + " already have an account");
        }
        String accountNumber = generateAccountNumber(1);
        String key = accountNumberGenerator.computeKey(accountNumber);
        Account account = AccountMapper.fromAccountRequestDTO(dto);
        account.setNumber(accountNumber);
        account.setKey(key);
        account.setCustomer(customer);
        Account savedAccount = accountRepository.save(account);
        log.debug("Created account with id: {}", savedAccount.getId());
        return AccountMapper.fromAccount(savedAccount);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponseDTO getAccountById(UUID id) {
        log.debug("In getAccountById()");
        Account account = findAccountById(id);
        log.debug("Account with id: {} found", account.getId());
        return AccountMapper.fromAccount(account);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponseDTO getAccountByNumber(String number) {
        log.debug("In getAccountByNumber()");
        Account account = accountRepository.findByNumber(number)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Account with number: %s not found", number)));
        log.debug("Account with number: {} found", account.getNumber());
        return AccountMapper.fromAccount(account);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponseDTO getAccountByCustomerId(UUID customerId) {
        log.debug("In getAccountByCustomerId()");
        Account account  = accountRepository.findByCustomerId(customerId).orElseThrow(() -> new ResourceNotFoundException(String.format("Account with customer's id: %s not found", customerId)));
        log.debug("Account with customer's id found");
        return AccountMapper.fromAccount(account);
    }

    @Override
    @Transactional
    public AccountResponseDTO activateAccount(UUID id) {
        log.debug("In activateAccount()");
        Account account = findAccountById(id);
        if (account.getStatus() == AccountStatus.ACTIVATED) {
            throw new ResourceAlreadyExistException("Account with id: " + id + " is already activated");
        }
        account.setStatus(AccountStatus.ACTIVATED);
        Account activatedAccount = accountRepository.save(account);
        log.debug("Activated account with id: {}", activatedAccount.getId());
        return AccountMapper.fromAccount(activatedAccount);
    }

    @Override
    @Transactional
    public AccountResponseDTO deactivateAccount(UUID id) {
        log.debug("In deactivateAccount()");
        Account account = findAccountById(id);
        if (account.getStatus() == AccountStatus.DEACTIVATED) {
            throw new ResourceAlreadyExistException("Account with id: " + id + " is already deactivated");
        }
        account.setStatus(AccountStatus.DEACTIVATED);
        Account deactivatedAccount = accountRepository.save(account);
        log.debug("Deactivated account with id: {} found", deactivatedAccount.getId());
        return AccountMapper.fromAccount(deactivatedAccount);
    }

    private Customer findCustomerById(UUID id) {
        log.debug("In findCustomerById()");
        return customerRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Customer with id: " + id + " not found")
        );
    }

    private Account findAccountById(UUID id) {
       return accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account with id: " + id + " not found"));
    }


    private String generateAccountNumber(int attempt) {
        log.debug("In generateAccountNumber() - tentative {}/{}", attempt, MAX_ATTEMPTS);
        String accountNumber = accountNumberGenerator.generateNumber();
        if (accountRepository.existsByNumber(accountNumber)) {
            if (attempt >= MAX_ATTEMPTS) {
                throw new IllegalStateException(
                        "Impossible de générer un numéro de compte unique après " + MAX_ATTEMPTS + " tentatives");
            }
            return generateAccountNumber(attempt + 1);
        }
        return accountNumber;
    }
}
