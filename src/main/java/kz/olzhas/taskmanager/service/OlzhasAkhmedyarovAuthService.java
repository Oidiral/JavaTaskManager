package kz.olzhas.taskmanager.service;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovAuthRequest;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovAuthResponse;
import kz.olzhas.taskmanager.dto.OlzhasAkhmedyarovRegisterRequest;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovRole;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovUser;
import kz.olzhas.taskmanager.exception.OlzhasAkhmedyarovBadRequestException;
import kz.olzhas.taskmanager.repository.OlzhasAkhmedyarovUserRepository;
import kz.olzhas.taskmanager.security.OlzhasAkhmedyarovJwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OlzhasAkhmedyarovAuthService {
    private final OlzhasAkhmedyarovUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final OlzhasAkhmedyarovJwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;
    private final OlzhasAkhmedyarovAsyncService asyncService;

    public void register(OlzhasAkhmedyarovRegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new OlzhasAkhmedyarovBadRequestException("Username already exists");
        }
        OlzhasAkhmedyarovUser user = OlzhasAkhmedyarovUser.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .role(OlzhasAkhmedyarovRole.ROLE_USER)
                .build();
        userRepository.save(user);
        asyncService.sendWelcomeEmail(user.getEmail());
    }

    public OlzhasAkhmedyarovAuthResponse login(OlzhasAkhmedyarovAuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtUtil.generateToken(userDetails);
        return new OlzhasAkhmedyarovAuthResponse(token);
    }
}
