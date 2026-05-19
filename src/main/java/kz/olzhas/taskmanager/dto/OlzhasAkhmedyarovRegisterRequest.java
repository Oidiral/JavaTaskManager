package kz.olzhas.taskmanager.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class OlzhasAkhmedyarovRegisterRequest {
    @NotBlank private String username;
    @NotBlank private String password;
    @NotBlank @Email private String email;
}
