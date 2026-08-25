package ga.aninf.ebank.Controller;

import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.dto.UserRequestDTO;
import ga.aninf.ebank.dto.UserResponseDTO;
import ga.aninf.ebank.entity.User;
import ga.aninf.ebank.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
  private final UserService service;

  public UserController(UserService service) {
    this.service = service;
  }

  @PreAuthorize("hasAuthority('ADMIN')")
  @PostMapping
  public ResponseEntity<UserResponseDTO> create(
      @Valid @RequestBody UserRequestDTO dto) {
    return new ResponseEntity<>(
                        service.createUser(dto),
                        HttpStatus.CREATED);
  }

  @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/liste")
    public ResponseEntity<List<User>> getAllUsers(){
    return new ResponseEntity<>(service.getAllUsers(), HttpStatus.OK);
    }

  // + GET/{id}, PUT/{id}, DELETE/{id}, roles
    @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable UUID id) {
      return ResponseEntity.ok(service.getUserById(id));
    }


  @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @PutMapping ("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable UUID id, @RequestBody UserRequestDTO dto) {
      return ResponseEntity.ok(service.updateUser(id,dto));
    }

  @PreAuthorize("hasAnyAuthority('ADMIN','USER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable UUID id) {
    service.deleteUserById(id);
    return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PatchMapping("/add-role/{userId}/roles/{roleId}")
    public ResponseEntity<UserResponseDTO> addRoleToUser(@PathVariable UUID userId, @PathVariable UUID roleId) {
     return ResponseEntity.ok(service.addRoleToUser(userId, roleId));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PatchMapping("/remove-role/{userId}/roles/{roleId}")
    public ResponseEntity<UserResponseDTO> removeRoleFromUser(@PathVariable UUID userId, @PathVariable UUID roleId) {
      return ResponseEntity.ok(service.removeRoleFromUser(userId, roleId));
    }


}

