package car.carenting.account.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
public class CustomerRegistrationRequest {

    @NotBlank(message = "Account name is required")
    @Size(max = 100)
    private String accountName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 200)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 200, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Please confirm your password")
    private String confirmPassword;

    @NotBlank(message = "Full name is required")
    @Size(max = 200)
    private String fullName;

    @NotBlank(message = "Mobile is required")
    @Size(max = 15)
    private String mobile;

    @NotNull(message = "Birthday is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    @NotBlank(message = "Identity card is required")
    @Size(max = 20)
    private String identityCard;

    @NotBlank(message = "Licence number is required")
    @Size(max = 20)
    private String licenceNumber;

    @NotNull(message = "Licence date is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate licenceDate;
}