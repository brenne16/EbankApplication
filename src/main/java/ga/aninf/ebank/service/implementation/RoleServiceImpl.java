package ga.aninf.ebank.service.implementation;

import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.dto.RoleRequestDTO;
import ga.aninf.ebank.dto.RoleResponseDTO;
import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.entity.User;
import ga.aninf.ebank.mapper.RoleMapper;
import ga.aninf.ebank.repository.RoleRepository;
import ga.aninf.ebank.repository.UserRepository;
import ga.aninf.ebank.service.RoleService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;



    @Override
    @Transactional
    public RoleResponseDTO createRole(RoleRequestDTO d){
        roleRepository.findByName(d.name()).ifPresent(r -> {
            try {
                throw new EntityAlreadyExistsException("Role already exists: " + d.name());
            } catch (EntityAlreadyExistsException e) {
                throw new RuntimeException(e);
            }
        });
        Role role = roleMapper.toEntity(d);
        return roleMapper.toResponse(roleRepository.save(role));
    }

    public RoleResponseDTO updateRole(UUID id, RoleRequestDTO d){
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Role not found: " + id));
        role.setName(d.name());
        role.setDescription(d.description());
        return roleMapper.toResponse(roleRepository.save(role));
    }
    public RoleResponseDTO getRoleById(UUID id){
        return roleRepository.findById(id)
                .map(roleMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Role not found: " + id));

    }

    public  RoleResponseDTO getRoleByName(String name){
        return roleRepository.findByName(name)
                .map(roleMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Role not found: " + name));
    }


    @Override
    public List<Role> getRoles(){
        return roleRepository.findAll();
    }

    public void deleteRoleById(UUID id){
        if (!roleRepository.existsById(id)) {
            throw new EntityNotFoundException("Role not found: " + id);
        }
        roleRepository.deleteById(id);

    }


}
