package br.gov.CE.Payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.gov.CE.Payroll.model.user;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<user, Integer> {
    Optional<user> findByUsername(String username);
    // List<user> findByEnabledTrue();
    // Optional<user> findByIdAndEnabledTrue(Integer id);
}
