package car.carenting.carrental.controller;

import car.carenting.car.repository.CarRepository;
import car.carenting.carrental.dto.CarRentalRequest;
import car.carenting.carrental.entity.CarRentalStatus;
import car.carenting.carrental.service.CarRentalService;
import car.carenting.customer.repository.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/car-rentals")
@RequiredArgsConstructor
public class CarRentalController {

    private final CarRentalService carRentalService;
    private final CarRepository carRepository;
    private final CustomerRepository customerRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rentals", carRentalService.findAll());
        return "carrental/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("rental", new CarRentalRequest());
        addFormData(model);
        model.addAttribute("pageTitle", "Create Car Rental");
        return "carrental/form";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("rental") CarRentalRequest request,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            addFormData(model);
            model.addAttribute("pageTitle", "Create Car Rental");
            return "carrental/form";
        }

        carRentalService.create(request);
        return "redirect:/car-rentals";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Integer id,
            Model model
    ) {
        var rental = carRentalService.findById(id);

        CarRentalRequest request = new CarRentalRequest();
        request.setCustomerId(rental.customerId());
        request.setCarId(rental.carId());
        request.setPickupDate(rental.pickupDate());
        request.setReturnDate(rental.returnDate());
        request.setRentPrice(rental.rentPrice());
        request.setStatus(rental.status());

        model.addAttribute("rental", request);
        model.addAttribute("rentalId", id);
        addFormData(model);
        model.addAttribute("pageTitle", "Edit Car Rental");

        return "carrental/form";
    }

    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable Integer id,
            @Valid @ModelAttribute("rental") CarRentalRequest request,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("rentalId", id);
            addFormData(model);
            model.addAttribute("pageTitle", "Edit Car Rental");
            return "carrental/form";
        }

        carRentalService.update(id, request);
        return "redirect:/car-rentals";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        carRentalService.delete(id);
        return "redirect:/car-rentals";
    }

    @GetMapping("/report")
    public String report(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,

            Model model
    ) {
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        if (startDate != null && endDate != null) {
            model.addAttribute(
                    "rentals",
                    carRentalService.getRentalReport(startDate, endDate)
            );
        }

        return "carrental/report";
    }

    private void addFormData(Model model) {
        model.addAttribute("customers", customerRepository.findAll());
        model.addAttribute("cars", carRepository.findAll());
        model.addAttribute("statuses", CarRentalStatus.values());
    }
}