package car.carenting.car.controller;

import car.carenting.car.dto.CarRequest;
import car.carenting.car.service.CarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("cars", carService.findAll());
        return "car/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("car", carService.findById(id));
        return "car/detail";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("car", new CarRequest());
        model.addAttribute("producers", carService.findAllProducers());
        model.addAttribute("pageTitle", "Create Car");
        return "car/form";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("car") CarRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("producers", carService.findAllProducers());
            model.addAttribute("pageTitle", "Create Car");
            return "car/form";
        }

        carService.create(request);
        return "redirect:/cars";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        var car = carService.findById(id);

        CarRequest request = new CarRequest();
        request.setCarName(car.carName());
        request.setCarModelYear(car.carModelYear());
        request.setColor(car.color());
        request.setCapacity(car.capacity());
        request.setDescription(car.description());
        request.setImportDate(car.importDate());
        request.setProducerId(car.producerId());
        request.setRentPrice(car.rentPrice());
        request.setStatus(car.status());

        model.addAttribute("car", request);
        model.addAttribute("carId", id);
        model.addAttribute("producers", carService.findAllProducers());
        model.addAttribute("pageTitle", "Edit Car");

        return "car/form";
    }

    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable Integer id,
            @Valid @ModelAttribute("car") CarRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("carId", id);
            model.addAttribute("producers", carService.findAllProducers());
            model.addAttribute("pageTitle", "Edit Car");
            return "car/form";
        }

        carService.update(id, request);
        return "redirect:/cars";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        boolean deleted = carService.delete(id);

        if (deleted) {
            redirectAttributes.addFlashAttribute(
                    "successMessage", "Car deleted successfully."
            );
        } else {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Car has rental history, so its status was changed instead of deleting."
            );
        }

        return "redirect:/cars";
    }
}