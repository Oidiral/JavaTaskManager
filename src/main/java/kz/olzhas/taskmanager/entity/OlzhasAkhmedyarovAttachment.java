package kz.olzhas.taskmanager.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "attachments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OlzhasAkhmedyarovAttachment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private String fileType;
    private String filePath;
    @ManyToOne
    @JoinColumn(name = "task_id")
    private OlzhasAkhmedyarovTask task;
}
