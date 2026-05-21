package kz.olzhas.taskmanager.controller;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovTaskDto;
import kz.olzhas.taskmanager.service.OlzhasAkhmedyarovTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class OlzhasAkhmedyarovTaskController {
    private final OlzhasAkhmedyarovTaskService taskService;

    @GetMapping
    public ResponseEntity<Page<OlzhasAkhmedyarovTaskDto>> getTasks(
            @RequestParam Long projectId,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return ResponseEntity.ok(taskService.getTasks(projectId, status, page, size, sortBy, sortDir));
    }
}
