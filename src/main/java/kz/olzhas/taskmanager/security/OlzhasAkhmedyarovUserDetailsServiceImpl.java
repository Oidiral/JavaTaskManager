package kz.olzhas.taskmanager.security;
import kz.olzhas.taskmanager.entity.OlzhasAkhmedyarovUser;
import kz.olzhas.taskmanager.repository.OlzhasAkhmedyarovUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OlzhasAkhmedyarovUserDetailsServiceImpl implements UserDetailsService {
    private final OlzhasAkhmedyarovUserRepository repository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        OlzhasAkhmedyarovUser user = repository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new OlzhasAkhmedyarovUserDetailsImpl(user);
    }
}
