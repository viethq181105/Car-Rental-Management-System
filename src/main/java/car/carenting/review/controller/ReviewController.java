package car.carenting.review.controller;

import car.carenting.carrental.repository.CarRentalRepository;
import car.carenting.review.dto.ReviewRequest;
import car.carenting.review.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final CarRentalRepository carRentalRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reviews", reviewService.findAll());
        return "review/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("review", new ReviewRequest());
        addFormData(model);
        model.addAttribute("pageTitle", "Create Review");
        return "review/form";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("review") ReviewRequest request,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            addFormData(model);
            model.addAttribute("pageTitle", "Create Review");
            return "review/form";
        }

        reviewService.create(request);
        return "redirect:/reviews";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Integer id,
            Model model
    ) {
        var review = reviewService.findById(id);

        ReviewRequest request = new ReviewRequest();
        request.setCarRentId(review.carRentId());
        request.setReviewStar(review.reviewStar());
        request.setComment(review.comment());

        model.addAttribute("review", request);
        model.addAttribute("reviewId", id);
        addFormData(model);
        model.addAttribute("pageTitle", "Edit Review");

        return "review/form";
    }

    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable Integer id,
            @Valid @ModelAttribute("review") ReviewRequest request,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("reviewId", id);
            addFormData(model);
            model.addAttribute("pageTitle", "Edit Review");
            return "review/form";
        }

        reviewService.update(id, request);
        return "redirect:/reviews";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        reviewService.delete(id);
        return "redirect:/reviews";
    }

    private void addFormData(Model model) {
        model.addAttribute("rentals", carRentalRepository.findAll());
    }
}