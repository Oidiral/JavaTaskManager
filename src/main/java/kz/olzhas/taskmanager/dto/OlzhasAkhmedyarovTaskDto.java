package kz.olzhas.taskmanager.dto;
import jakarta.validation.constraints.NotBlank;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovTask;
import lombok.Data;

@Data
public class OlzhasAkhmedyarovTaskDto {
    private Long id;
    @NotBlank
    private String title;
    private String description;
    private String status;
    private String priority;
    
    public static OlzhasAkhmedyarovTaskDto fromEntity(OlzhasAkhmedyarovTask task) {
        OlzhasAkhmedyarovTaskDto dto = new OlzhasAkhmedyarovTaskDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        return dto;
    }
}
