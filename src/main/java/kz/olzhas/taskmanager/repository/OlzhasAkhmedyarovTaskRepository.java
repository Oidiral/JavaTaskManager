package kz.olzhas.taskmanager.repository;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OlzhasAkhmedyarovTaskRepository extends JpaRepository<OlzhasAkhmedyarovTask, Long> {
    Page<OlzhasAkhmedyarovTask> findByProjectId(Long projectId, Pageable pageable);
    Page<OlzhasAkhmedyarovTask> findByProjectIdAndStatus(Long projectId, String status, Pageable pageable);
}
