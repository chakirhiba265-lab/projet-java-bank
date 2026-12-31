package com.smartbank.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Generated;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Generated @Column(insertable = false, updatable = false)
    private String reference;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private BigDecimal amount;

    @ManyToOne @JoinColumn(name = "source_account_id")
    private Account sourceAccount;

    @ManyToOne @JoinColumn(name = "destination_account_id")
    private Account destinationAccount;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status = TransactionStatus.VALIDATED;

    @Generated @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    public UUID getId() { return id; }
    public String getReference() { return reference; }
    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Account getSourceAccount() { return sourceAccount; }
    public void setSourceAccount(Account a) { this.sourceAccount = a; }
    public Account getDestinationAccount() { return destinationAccount; }
    public void setDestinationAccount(Account a) { this.destinationAccount = a; }
    public TransactionStatus getStatus() { return status; }
    public void setStatus(TransactionStatus status) { this.status = status; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
}