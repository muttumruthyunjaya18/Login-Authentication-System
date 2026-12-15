package com.example.loginauth.controller;

import com.example.loginauth.dto.RegistrationForm;
import com.example.loginauth.service.DuplicateRegistrationException;
import com.example.loginauth.service.RegistrationService;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/register")
    public String registrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("registrationForm") RegistrationForm form,
            BindingResult bindingResult
    ) {
        if (form.getPassword() != null
                && !form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "password.mismatch", "Passwords do not match.");
        }

        if (form.getPassword() != null
                && form.getPassword().getBytes(StandardCharsets.UTF_8).length > 72) {
            bindingResult.rejectValue("password", "password.tooLong",
                    "Password must not exceed 72 UTF-8 bytes.");
        }

        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            registrationService.register(form);
        } catch (DuplicateRegistrationException exception) {
            bindingResult.rejectValue(exception.getField(), "duplicate", exception.getMessage());
            return "register";
        }

        return "redirect:/login?registered";
    }
}
