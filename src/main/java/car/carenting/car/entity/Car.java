package car.carenting.car.entity;

import car.carenting.carproducer.entity.CarProducer;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "car_id")
    private Integer carId;

    @Nationalized
    @Column(name = "car_name", length = 200, nullable = false)
    private String carName;

    @Column(name = "car_model_year", nullable = false)
    private Integer carModelYear;

    @Nationalized
    @Column(name = "color", length = 50, nullable = false)
    private String color;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Nationalized
    @Column(name = "description", length = 1000, nullable = false)
    private String description;

    @Column(name = "import_date", nullable = false)
    private LocalDate importDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producer_id", nullable = false)
    private CarProducer producer;

    @Column(name = "rent_price", precision = 10, scale = 0, nullable = false)
    private BigDecimal rentPrice;

    @Enumerated(EnumType.STRING)
    @Nationalized
    @Column(name = "status", length = 10, nullable = false)
    private CarStatus status;
}
