package ga.aninf.ebank.service.implementation;

import ga.aninf.ebank.dto.PageDTO;
import ga.aninf.ebank.dto.UserRequestDTO;
import ga.aninf.ebank.dto.UserResponseDTO;
import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.entity.User;
import ga.aninf.ebank.exception.ResourceAlreadyExistException;
import ga.aninf.ebank.exception.ResourceNotFoundException;
import ga.aninf.ebank.mapper.UserMapper;
import ga.aninf.ebank.repository.RoleRepository;
import ga.aninf.ebank.repository.UserRepository;
import ga.aninf.ebank.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
   private final RoleRepository roleRepository;
   private final UserMapper userMapper;
   private final PasswordEncoder passwordEncoder;

   @Override
   @Transactional
  public UserResponseDTO createUser(UserRequestDTO d) {
       if (userRepository.existsByEmail(d.getEmail())) {
           throw new IllegalArgumentException("Un utilisateur avec cet email existe déjà");
       }

       User user = userMapper.toEntity(d);
       user.setPassword(passwordEncoder.encode(d.getPassword()));

        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

   @Override
   @Transactional
    public UserResponseDTO changePassword(String oldPassword, String newPassword) {
        User user = getCurrentUser();

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new IllegalArgumentException("Ancien mot de passe incorrect");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }


    @Override
    @Transactional
   public UserResponseDTO updateUser(UUID id, UserRequestDTO d) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable avec id : " + id));

        if(!user.getEmail().equals(d.getEmail())) {
            if(userRepository.existsByEmail(d.getEmail())) {
                throw new ResourceAlreadyExistException("L' email existe déja");
            }
        }
        userMapper.updateEntityFromDto(d, user);

        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    @Override
    public UserResponseDTO getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable avec id : " + id));
        return userMapper.toDto(user);
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable avec email : " + email));
        return userMapper.toDto(user);
    }
    @Override
    public  List<User> getAllUsers(){
       return userRepository.findAll();
    }


    @Override
    @Transactional
    public void deleteUserById(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Utilisateur introuvable avec id : " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public UserResponseDTO addRoleToUser(UUID userId, UUID roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable avec id : " + userId));
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Rôle introuvable avec id : " + roleId));

//        Set<Role> roles = (Set<Role>) user.getRoles();
//        if (roles == null) {
//            roles = new HashSet<>();
//        }
//        roles.add(role);
//        user.setRoles((List<Role>) roles);

        user.getRoles().add(role);

        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    @Override
    @Transactional
    public UserResponseDTO removeRoleFromUser(UUID userId, UUID roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable avec id : " + userId));
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Rôle introuvable avec id : " + roleId));

        if (user.getRoles() != null) {
            user.getRoles().remove(role);
        }

        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    private User getCurrentUser() {

      throw new UnsupportedOperationException("À implémenter selon ta gestion de l'authentification");
    }
}
