package car.carenting.customer.controller;

import car.carenting.car.dto.CarResponse;
import car.carenting.customer.dto.CustomerProfileRequest;
import car.carenting.customer.dto.CustomerResponse;
import car.carenting.customer.service.CustomerPortalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerPageController {

    private final CustomerPortalService portalService;

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        model.addAttribute("profile", portalService.getProfile(authentication.getName()));
        return "customer/profile";
    }

    @GetMapping("/profile/edit")
    public String editProfile(Authentication authentication, Model model) {
        CustomerResponse profile = portalService.getProfile(authentication.getName());
        CustomerProfileRequest request = new CustomerProfileRequest();
        request.setFullName(profile.fullName());
        request.setMobile(profile.mobile());
        request.setBirthday(profile.birthday());
        request.setIdentityCard(profile.identityCard());
        request.setLicenceNumber(profile.licenceNumber());
        request.setLicenceDate(profile.licenceDate());
        model.addAttribute("profileRequest", request);
        return "customer/profile-form";
    }

    @PostMapping("/profile/edit")
    public String updateProfile(
            Authentication authentication,
            @Valid @ModelAttribute("profileRequest") CustomerProfileRequest request,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "customer/profile-form";
        }
        try {
            portalService.updateProfile(authentication.getName(), request);
            redirectAttributes.addFlashAttribute("successMessage", "Profile updated successfully.");
            return "redirect:/customer/profile";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "customer/profile-form";
        }
    }

    @GetMapping("/cars")
    public String cars(Model model) {
        model.addAttribute("cars", portalService.getAvailableCars());
        return "customer/cars";
    }

    @GetMapping("/cars/{id}")
    public String carDetail(@PathVariable Integer id, Model model) {
        model.addAttribute("car", portalService.getAvailableCar(id));
        return "customer/car-detail";
    }

    @GetMapping("/rentals/new")
    public String rentalForm(Model model) {
        model.addAttribute("cars", portalService.getAvailableCars());
        model.addAttribute("carIds", List.of());
        model.addAttribute("pickupDate", LocalDate.now().plusDays(1));
        model.addAttribute("returnDate", LocalDate.now().plusDays(2));
        return "customer/rental-form";
    }

    @PostMapping("/rentals")
    public String createRental(
            Authentication authentication,
            @RequestParam(required = false) List<Integer> carIds,
            @RequestParam LocalDate pickupDate,
            @RequestParam LocalDate returnDate,
            RedirectAttributes redirectAttributes,
            Model model) {
        try {
            portalService.createRental(authentication.getName(), carIds, pickupDate, returnDate);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Rental request created successfully.");
            return "redirect:/customer/rentals";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("cars", portalService.getAvailableCars());
            model.addAttribute("carIds", carIds == null ? List.of() : carIds);
            model.addAttribute("pickupDate", pickupDate);
            model.addAttribute("returnDate", returnDate);
            return "customer/rental-form";
        }
    }

    @GetMapping("/rentals")
    public String rentalHistory(Authentication authentication, Model model) {
        model.addAttribute("rentals", portalService.getRentalHistory(authentication.getName()));
        return "customer/rental-history";
    }
}
