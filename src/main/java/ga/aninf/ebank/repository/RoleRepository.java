package ga.aninf.ebank.repository;

import ga.aninf.ebank.entity.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface RoleRepository
                   extends JpaRepository<Role, UUID> {

    Optional<Role> findByName(String name);

    @Query("""
              SELECT r FROM Role r
              WHERE LOWER(r.name) LIKE LOWER(:kw)
              OR LOWER(r.description) LIKE LOWER(:kw)
           """)

    Page<Role> search(@Param("kw") String kw,
                  Pageable pageable);
    @Query("""
              SELECT r FROM Role r
             
           """)
    Page<Role> findAll(Pageable pageable);


}
