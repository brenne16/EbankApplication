package ga.aninf.ebank.mapper;

import ga.aninf.ebank.dto.AbstractAuditResponseDTO;
import ga.aninf.ebank.dto.UserRequestDTO;
import ga.aninf.ebank.dto.UserResponseDTO;
import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;


@Slf4j
@Component
public class UserMapper {


        public User toEntity(UserRequestDTO dto) {
                log.info("dto: {}", dto);
                log.info("email: {}", dto.getEmail());
        User user = new User();
        user.setFirstname(dto.firstname());
        user.setLastname(dto.lastname());
        user.setEmail(dto.email());
        return user;
        }

        public UserResponseDTO toResponse(User user) {
List<Role> roles = user.getRoles().stream().toList();
return new UserResponseDTO(
                user.getId(), user.getFirstname(),
                user.getLastname(), user.getEmail(),
                user.getEnabled(), toAudit(user), roles);
}

        private AbstractAuditResponseDTO toAudit(User user) {
                return new AbstractAuditResponseDTO(user.getCreateBy(),user.getCreatedDate(),user.getLastModifiedBy(),user.getLastModifiedDate());
        }

        public UserResponseDTO toDto(User saved) {
                return new UserResponseDTO(
                        saved.getId(),
                        saved.getFirstname(),
                        saved.getLastname(),
                        saved.getEmail(),
                        saved.getEnabled(),
                        toAudit(saved),
                        saved.getRoles()

                );
        }

        public void updateEntityFromDto(UserRequestDTO d, User user) {
                user.setFirstname(d.firstname());
                user.setLastname(d.lastname());
                user.setEmail(d.email());

        }
}