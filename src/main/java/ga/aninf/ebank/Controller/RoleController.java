package ga.aninf.ebank.Controller;

import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.dto.RoleRequestDTO;
import ga.aninf.ebank.dto.RoleResponseDTO;
import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.entity.User;
import ga.aninf.ebank.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public ResponseEntity<RoleResponseDTO> create(@Valid @RequestBody RoleRequestDTO dto) {
        return new ResponseEntity<>(service.createRole(dto), HttpStatus.CREATED);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/{id}")
    public RoleResponseDTO getById(@PathVariable UUID id) {
        return service.getRoleById(id);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/by-name/{name}")
    public RoleResponseDTO getByName(@PathVariable String name) {
        return service.getRoleByName(name);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/lister")
    public ResponseEntity<List<Role>> getRoles(){
        return new ResponseEntity<>(service.getRoles(), HttpStatus.OK);
    }


    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public RoleResponseDTO update(@PathVariable UUID id, @Valid @RequestBody RoleRequestDTO dto) {
        return service.updateRole(id, dto);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteRoleById(id);
        return ResponseEntity.noContent().build();
    }
}