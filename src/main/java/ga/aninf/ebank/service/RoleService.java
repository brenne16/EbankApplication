package ga.aninf.ebank.service;
import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.dto.RoleRequestDTO;
import ga.aninf.ebank.dto.RoleResponseDTO;
import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.entity.User;

import java.util.*;

public interface RoleService {
  RoleResponseDTO createRole(RoleRequestDTO d);
  RoleResponseDTO updateRole(UUID id,RoleRequestDTO d);
  RoleResponseDTO getRoleById(UUID id);
  RoleResponseDTO getRoleByName(String name);
  List<Role> getRoles();
  //PageDTO<RoleResponseDTO> getRoles(String keyword, int page, int size);
  void deleteRoleById(UUID id);
  }

