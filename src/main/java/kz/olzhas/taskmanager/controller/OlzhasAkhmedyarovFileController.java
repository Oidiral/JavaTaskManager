package kz.olzhas.taskmanager.controller;
import kz.olzhas.taskmanager.service.OlzhasAkhmedyarovAsyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class OlzhasAkhmedyarovFileController {
    private final OlzhasAkhmedyarovAsyncService asyncService;

    @PostMapping("/upload")
    public ResponseEntity<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        // Logic to save file goes here. Simulating async processing:
        asyncService.processFileUpload(file.getOriginalFilename());
        return ResponseEntity.ok(Map.of("message", "File uploaded and processing started"));
    }
    
    @GetMapping("/download/{filename}")
    public ResponseEntity<String> downloadFile(@PathVariable String filename) {
        return ResponseEntity.ok("File content simulation for: " + filename);
    }
}
