package kz.olzhas.taskmanager.repository;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OlzhasAkhmedyarovUserRepository extends JpaRepository<OlzhasAkhmedyarovUser, Long> {
    Optional<OlzhasAkhmedyarovUser> findByUsername(String username);
    boolean existsByUsername(String username);
}
