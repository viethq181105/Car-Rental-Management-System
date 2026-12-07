package car.carenting.carproducer.controller;

import car.carenting.carproducer.dto.CarProducerRequest;
import car.carenting.carproducer.service.CarProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/car-producers")
@RequiredArgsConstructor
public class CarProducerController {

    private final CarProducerService carProducerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("producers", carProducerService.findAll());
        return "carproducer/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("producer", new CarProducerRequest());
        model.addAttribute("pageTitle", "Create Car Producer");
        return "carproducer/form";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("producer") CarProducerRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Create Car Producer");
            return "carproducer/form";
        }

        carProducerService.create(request);
        return "redirect:/car-producers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        var producer = carProducerService.findById(id);

        CarProducerRequest request = new CarProducerRequest();
        request.setProducerName(producer.producerName());
        request.setAddress(producer.address());
        request.setCountry(producer.country());

        model.addAttribute("producer", request);
        model.addAttribute("producerId", id);
        model.addAttribute("pageTitle", "Edit Car Producer");

        return "carproducer/form";
    }

    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable Integer id,
            @Valid @ModelAttribute("producer") CarProducerRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("producerId", id);
            model.addAttribute("pageTitle", "Edit Car Producer");
            return "carproducer/form";
        }

        carProducerService.update(id, request);
        return "redirect:/car-producers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        carProducerService.delete(id);
        return "redirect:/car-producers";
    }
}
