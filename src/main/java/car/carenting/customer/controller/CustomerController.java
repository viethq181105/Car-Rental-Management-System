package car.carenting.customer.controller;

import car.carenting.account.entity.AccountRole;
import car.carenting.account.repository.AccountRepository;
import car.carenting.customer.dto.CustomerRequest;
import car.carenting.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final AccountRepository accountRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customer/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("customer", new CustomerRequest());
        model.addAttribute("accounts", accountRepository.findAllByRole(AccountRole.CUSTOMER));
        model.addAttribute("pageTitle", "Create Customer");
        return "customer/form";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("customer") CustomerRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("accounts", accountRepository.findAllByRole(AccountRole.CUSTOMER));
            model.addAttribute("pageTitle", "Create Customer");
            return "customer/form";
        }

        customerService.create(request);
        return "redirect:/customers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        var customer = customerService.findById(id);

        CustomerRequest request = new CustomerRequest();
        request.setFullName(customer.fullName());
        request.setMobile(customer.mobile());
        request.setBirthday(customer.birthday());
        request.setIdentityCard(customer.identityCard());
        request.setLicenceNumber(customer.licenceNumber());
        request.setLicenceDate(customer.licenceDate());
        request.setAccountId(customer.accountId());

        model.addAttribute("customer", request);
        model.addAttribute("customerId", id);
        model.addAttribute("accounts", accountRepository.findAllByRole(AccountRole.CUSTOMER));
        model.addAttribute("pageTitle", "Edit Customer");

        return "customer/form";
    }

    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable Integer id,
            @Valid @ModelAttribute("customer") CustomerRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("customerId", id);
            model.addAttribute("accounts", accountRepository.findAllByRole(AccountRole.CUSTOMER));
            model.addAttribute("pageTitle", "Edit Customer");
            return "customer/form";
        }

        customerService.update(id, request);
        return "redirect:/customers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        customerService.delete(id);
        return "redirect:/customers";
    }
}