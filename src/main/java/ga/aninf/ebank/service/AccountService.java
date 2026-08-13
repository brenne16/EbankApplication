package ga.aninf.ebank.service;

import ga.aninf.ebank.dto.AccountRequestDTO;
import ga.aninf.ebank.dto.AccountResponseDTO;

import java.util.UUID;

public interface AccountService {
    AccountResponseDTO createAccount(AccountRequestDTO dto);
    AccountResponseDTO getAccountById(UUID id);
    AccountResponseDTO getAccountByNumber(String number);
    AccountResponseDTO getAccountByCustomerId(UUID customerId);
    AccountResponseDTO activateAccount(UUID id);
    AccountResponseDTO deactivateAccount(UUID id);
}
