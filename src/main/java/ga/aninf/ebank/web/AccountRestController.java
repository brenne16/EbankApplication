package ga.aninf.ebank.web;

import ga.aninf.ebank.dto.AccountRequestDTO;
import ga.aninf.ebank.dto.AccountResponseDTO;
import ga.aninf.ebank.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
public class AccountRestController {

    private final AccountService accountService;

    public AccountRestController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponseDTO> createAccount(@Valid @RequestBody AccountRequestDTO dto) {
        AccountResponseDTO response = accountService.createAccount(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> getAccountById(@PathVariable UUID id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<AccountResponseDTO> getAccountByNumber(@PathVariable String number) {
        return ResponseEntity.ok(accountService.getAccountByNumber(number));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<AccountResponseDTO> getAccountByCustomerId(@PathVariable UUID customerId) {
        return ResponseEntity.ok(accountService.getAccountByCustomerId(customerId));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<AccountResponseDTO> activateAccount(@PathVariable UUID id) {
        return ResponseEntity.ok(accountService.activateAccount(id));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<AccountResponseDTO> deactivateAccount(@PathVariable UUID id) {
        return ResponseEntity.ok(accountService.deactivateAccount(id));
    }
}
