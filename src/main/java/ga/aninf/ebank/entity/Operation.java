package ga.aninf.ebank.entity;

import ga.aninf.ebank.enums.Currency;
import ga.aninf.ebank.enums.OperationType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class Operation extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, updatable = false)
    private String reference;

    @Column(nullable = false, updatable = false)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false)
    private Currency currency;

    @Column(nullable = false, updatable = false)
    @Enumerated(EnumType.STRING)
    private OperationType type;

    @ManyToOne
    private Account account;

    public Operation(String reference, BigDecimal amount, Currency currency, OperationType type) {
        this.reference = reference;
        this.amount = amount;
        this.currency = currency;
        this.type = type;
    }

    public Operation() {
        super();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public OperationType getType() {
        return type;
    }

    public void setType(OperationType type) {
        this.type = type;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "Operation{" +
                "currency=" + currency +
                ", amount=" + amount +
                ", reference='" + reference + '\'' +
                ", id=" + id +
                '}';
    }
}
