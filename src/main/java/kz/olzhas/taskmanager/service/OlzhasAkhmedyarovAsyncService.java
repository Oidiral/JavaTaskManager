package kz.olzhas.taskmanager.service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class OlzhasAkhmedyarovAsyncService {
    @Async
    public CompletableFuture<Void> sendWelcomeEmail(String email) {
        log.info("Sending async welcome email to: {}", email);
        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        log.info("Email sent to: {}", email);
        return CompletableFuture.completedFuture(null);
    }
    
    @Async
    public CompletableFuture<Void> processFileUpload(String fileName) {
        log.info("Processing file async: {}", fileName);
        try { Thread.sleep(3000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        log.info("Finished processing file: {}", fileName);
        return CompletableFuture.completedFuture(null);
    }
}
