package kz.olzhas.taskmanager.controller;
import jakarta.validation.Valid;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovAuthRequest;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovAuthResponse;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovRegisterRequest;
import kz.olzhas.taskmanager.service.OlzhasAkhmedyarovAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class OlzhasAkhmedyarovAuthController {
    private final OlzhasAkhmedyarovAuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody OlzhasAkhmedyarovRegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<OlzhasAkhmedyarovAuthResponse> login(@Valid @RequestBody OlzhasAkhmedyarovAuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
