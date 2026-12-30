package techstarter_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import techstarter_backend.model.Registration;
import techstarter_backend.repository.RegistrationRepository;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationQueryController {

    private final RegistrationRepository repository;

    public RegistrationQueryController(RegistrationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Registration> findAll() {
        return repository.findAll();
    }
}