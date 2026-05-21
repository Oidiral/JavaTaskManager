package kz.olzhas.taskmanager.service;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovTaskDto;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovTask;
import kz.olzhas.taskmanager.repository.OlzhasAkhmedyarovTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OlzhasAkhmedyarovTaskService {
    private final OlzhasAkhmedyarovTaskRepository taskRepository;

    public Page<OlzhasAkhmedyarovTaskDto> getTasks(Long projectId, String status, int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<OlzhasAkhmedyarovTask> tasks;
        if (status != null && !status.isEmpty()) {
            tasks = taskRepository.findByProjectIdAndStatus(projectId, status, pageable);
        } else {
            tasks = taskRepository.findByProjectId(projectId, pageable);
        }
        return tasks.map(OlzhasAkhmedyarovTaskDto::fromEntity);
    }
}
