package ga.aninf.ebank.mapper;

import ga.aninf.ebank.dto.RoleRequestDTO;
import ga.aninf.ebank.dto.AbstractAuditResponseDTO;
import ga.aninf.ebank.dto.RoleResponseDTO;
import ga.aninf.ebank.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

        public Role toEntity(RoleRequestDTO dto) {
        Role role = new Role();
        role.setName(dto.name());
        role.setDescription(dto.description());
         return role;
    }


        public RoleResponseDTO toResponse(Role role) {
                return new RoleResponseDTO(
                             role.getId(), role.getName(),
                             role.getDescription(),
                        toAudit(role));
       }

    private AbstractAuditResponseDTO toAudit(Role role) {
            return new AbstractAuditResponseDTO(role.getCreateBy(),role.getCreatedDate(),role.getLastModifiedBy(),role.getLastModifiedDate());
    }
}
