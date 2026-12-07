package car.carenting.review.entity;

import car.carenting.carrental.entity.CarRental;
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
@Table(name = "review")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_rent_id", nullable = false)
    private CarRental carRental;

    @Column(name = "review_star", nullable = false)
    private Integer reviewStar;

    @Nationalized
    @Column(name = "comment", length = 500, nullable = false)
    private String comment;
}
