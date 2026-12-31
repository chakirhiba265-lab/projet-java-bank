package com.smartbank.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Generated;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "credits")
public class Credit {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne @JoinColumn(name = "customer_id")
    private Customer customer;

    private BigDecimal amount;

    @Column(name = "duration_months")
    private int durationMonths;

    @Enumerated(EnumType.STRING)
    private CreditStatus status = CreditStatus.PENDING;

    @Generated @Column(name = "requested_at", insertable = false, updatable = false)
    private OffsetDateTime requestedAt;

    public UUID getId() { return id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int months) { this.durationMonths = months; }
    public CreditStatus getStatus() { return status; }
    public void setStatus(CreditStatus status) { this.status = status; }
    public OffsetDateTime getRequestedAt() { return requestedAt; }
}