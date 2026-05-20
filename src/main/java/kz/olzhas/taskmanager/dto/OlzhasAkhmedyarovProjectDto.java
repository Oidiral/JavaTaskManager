package kz.olzhas.taskmanager.dto;
import jakarta.validation.constraints.NotBlank;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovProject;
import lombok.Data;

@Data
public class OlzhasAkhmedyarovProjectDto {
    private Long id;
    @NotBlank
    private String name;
    private String description;
    
    public static OlzhasAkhmedyarovProjectDto fromEntity(OlzhasAkhmedyarovProject project) {
        OlzhasAkhmedyarovProjectDto dto = new OlzhasAkhmedyarovProjectDto();
        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        return dto;
    }
}
