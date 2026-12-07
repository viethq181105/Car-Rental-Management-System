package car.carenting.customer.entity;

import car.carenting.account.entity.Account;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.Nationalized;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Integer customerId;

    @Nationalized
    @Column(name = "full_name", length = 200, nullable = false)
    private String fullName;

    @Column(name = "mobile", length = 15, nullable = false)
    private String mobile;

    @Column(name = "birthday", nullable = false)
    private LocalDate birthday;

    @Column(name = "identity_card", length = 20, nullable = false)
    private String identityCard;

    @Column(name = "licence_number", length = 20, nullable = false)
    private String licenceNumber;

    @Column(name = "licence_date", nullable = false)
    private LocalDate licenceDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;
}
