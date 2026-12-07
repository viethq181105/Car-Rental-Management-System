package car.carenting.carproducer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "car_producer")
public class CarProducer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "producer_id")
    private Integer producerId;

    @Nationalized
    @Column(name = "producer_name", length = 100, nullable = false)
    private String producerName;

    @Nationalized
    @Column(name = "address", length = 200, nullable = false)
    private String address;

    @Nationalized
    @Column(name = "country", length = 100, nullable = false)
    private String country;
}