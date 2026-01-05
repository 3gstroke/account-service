package org.gstroke.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import org.gstroke.enums.AccountStatus;
import org.gstroke.enums.AccountType;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts", schema = "account_db")
@SequenceGenerator(
        name = "accounts_seq",
        sequenceName = "account_db.accounts_seq",
        allocationSize = 1
)
public class Account extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "accounts_seq")
    public Long id;

    @Column(name = "account_number", unique = true, nullable = false)
    public String accountNumber;

    @Column(name = "customer_id", nullable = false)
    public Long customerId;

    @Column(nullable = false)
    public BigDecimal balance;

    @Enumerated(EnumType.STRING)
    public AccountType type;

    @Enumerated(EnumType.STRING)
    public AccountStatus status;

    public boolean hasSufficientBalance(BigDecimal amount) {
        return balance.compareTo(amount) >= 0;
    }
}