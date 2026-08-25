package ga.aninf.ebank.web;

import ga.aninf.ebank.dto.OperationRequestDTO;
import ga.aninf.ebank.dto.OperationResponseDTO;
import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.service.OperationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/operations")
public class OperationRestController {

    private final OperationService operationService;

    public OperationRestController(OperationService operationService) {
        this.operationService = operationService;
    }

    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @PostMapping
    public ResponseEntity<OperationResponseDTO> createOperation(@Valid @RequestBody OperationRequestDTO dto) {
        OperationResponseDTO response = operationService.createOperation(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @GetMapping("/{id}")
    public ResponseEntity<OperationResponseDTO> getOperationById(@PathVariable UUID id) {
        return ResponseEntity.ok(operationService.getOperationById(id));
    }

    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @GetMapping("/reference/{reference}")
    public ResponseEntity<OperationResponseDTO> getOperationByReference(@PathVariable String reference) {
        return ResponseEntity.ok(operationService.getOperationByReference(reference));
    }

    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @GetMapping
    public ResponseEntity<PageDTO<OperationResponseDTO>> getOperations(
            @RequestParam UUID accountId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(operationService.getOperations(accountId, page, size));
    }
}
