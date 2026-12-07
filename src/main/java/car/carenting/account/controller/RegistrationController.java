package car.carenting.account.controller;

import car.carenting.account.dto.CustomerRegistrationRequest;
import car.carenting.account.service.CustomerRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class RegistrationController {

    private final CustomerRegistrationService registrationService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registrationRequest",
                new CustomerRegistrationRequest());
        return "account/register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("registrationRequest")
            CustomerRegistrationRequest request,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            bindingResult.rejectValue(
                    "confirmPassword",
                    "password.mismatch",
                    "Passwords do not match"
            );
        }

        if (bindingResult.hasErrors()) {
            return "account/register";
        }

        try {
            registrationService.register(request);
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Registration successful. Please login."
            );
            return "redirect:/login";

        } catch (IllegalArgumentException e) {
            model.addAttribute("registrationError", e.getMessage());
            return "account/register";
        }
    }
}