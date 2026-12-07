package car.carenting.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
public class CustomerRequest {

    @NotBlank(message = "Full name is required")
    @Size(max = 200, message = "Full name must not exceed 200 characters")
    private String fullName;

    @NotBlank(message = "Mobile is required")
    @Size(max = 15, message = "Mobile must not exceed 15 characters")
    private String mobile;

    @NotNull(message = "Birthday is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    @NotBlank(message = "Identity card is required")
    @Size(max = 20, message = "Identity card must not exceed 20 characters")
    private String identityCard;

    @NotBlank(message = "Licence number is required")
    @Size(max = 20, message = "Licence number must not exceed 20 characters")
    private String licenceNumber;

    @NotNull(message = "Licence date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate licenceDate;

    @NotNull(message = "Account is required")
    private Integer accountId;
}