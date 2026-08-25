package ga.aninf.ebank.service;

import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.dto.UserRequestDTO;
import ga.aninf.ebank.dto.UserResponseDTO;
import ga.aninf.ebank.entity.User;

import java.util.List;
import java.util.UUID;

public interface UserService {
  UserResponseDTO createUser(UserRequestDTO d);
  UserResponseDTO changePassword(String oldPassword, String newPassword);
  UserResponseDTO updateUser(UUID id, UserRequestDTO d);
  UserResponseDTO getUserById(UUID id);
  UserResponseDTO getUserByEmail(String email);
  //PageDTO<UserResponseDTO> getUsers(String keyword, int page, int size);
  List<User> getAllUsers();
  void deleteUserById(UUID id);
  UserResponseDTO addRoleToUser(UUID roleId, UUID userId);
  UserResponseDTO removeRoleFromUser(UUID roleId, UUID userId);
}
