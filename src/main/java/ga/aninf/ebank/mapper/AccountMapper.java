package ga.aninf.ebank.mapper;

import ga.aninf.ebank.dto.*;
import ga.aninf.ebank.entity.Account;
import ga.aninf.ebank.enums.AccountStatus;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class AccountMapper {

    private AccountMapper() {
        super();
    }


    public static @NonNull Account fromAccountRequestDTO(final @NonNull AccountRequestDTO dto) {
        final Account account = new Account();
        account.setBalance(BigDecimal.ZERO);
        account.setCurrency(dto.currency());
        account.setStatus(AccountStatus.ACTIVATED);
        return account;
    }

    public static AccountResponseDTO fromAccount(final Account account) {
        if(account == null) {
            return null;
        }
        CustomerResponseDTO customer = CustomerMapper.fromCustomer(account.getCustomer());
        final AbstractAuditResponseDTO audit = new AbstractAuditResponseDTO(
                account.getCreateBy(),
                account.getCreatedDate(),
                account.getLastModifiedBy(),
                account.getLastModifiedDate()
        );
        return new AccountResponseDTO(
                account.getId(),
                account.getNumber(),
                account.getKey(),
                account.getBalance(),
                account.getCurrency(),
                account.getStatus(),
                customer,
                audit
        );
    }

    public static List<AccountResponseDTO> fromAccounts(final @NonNull List<Account> accounts) {
        return accounts.stream().filter(Objects::nonNull).map(AccountMapper::fromAccount).toList();
    }

    @Contract("_ -> new")
    public static @NonNull PageDTO<AccountResponseDTO> fromAccounts(final @NonNull Page<Account> accounts) {
        return new  PageDTO<>(accounts, fromAccounts(accounts.getContent()));
    }


}
