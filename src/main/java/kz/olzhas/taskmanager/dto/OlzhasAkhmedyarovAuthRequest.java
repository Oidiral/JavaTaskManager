package kz.olzhas.taskmanager.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class OlzhasAkhmedyarovAuthRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
