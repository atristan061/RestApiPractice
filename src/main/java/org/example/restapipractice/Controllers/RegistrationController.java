package org.example.restapipractice.Controllers;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.restapipractice.DTO.RegistrationRequest;
import org.example.restapipractice.Service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/register")
public class RegistrationController {
    private final UserService userService;

    @GetMapping
    public String showRegisterForm (Model model) {
            model.addAttribute("regRequest", new RegistrationRequest());
        return "registerPage";
    }

    @PostMapping("/submit")
    public String submitRegistration (@Valid
                                      @ModelAttribute("regRequest")
                                      RegistrationRequest registrationRequest,
                                      BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "registerPage";
        userService.registerUser(registrationRequest);

        return "redirect:/login";
    }
}
