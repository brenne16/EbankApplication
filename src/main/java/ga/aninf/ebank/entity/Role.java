package ga.aninf.ebank.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Role extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String name;

    private String description;
}
