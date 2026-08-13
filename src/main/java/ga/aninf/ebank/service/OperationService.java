package ga.aninf.ebank.service;

import ga.aninf.ebank.dto.OperationRequestDTO;
import ga.aninf.ebank.dto.OperationResponseDTO;
import ga.aninf.ebank.dto.PageDTO;

import java.util.UUID;

public interface OperationService {

    OperationResponseDTO createOperation(OperationRequestDTO dto);

    OperationResponseDTO getOperationById(UUID id);

    OperationResponseDTO getOperationByReference(String reference);

    PageDTO<OperationResponseDTO> getOperations(UUID accountId, int page, int size);
}
