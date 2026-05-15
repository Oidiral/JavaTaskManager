package kz.olzhas.taskmanager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class OlzhasAkhmedyarovTaskManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(OlzhasAkhmedyarovTaskManagementApplication.class, args);
    }
}
