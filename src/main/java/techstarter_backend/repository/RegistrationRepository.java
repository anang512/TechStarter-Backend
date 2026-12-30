package techstarter_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import techstarter_backend.model.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}