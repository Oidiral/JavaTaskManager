package kz.olzhas.taskmanager.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OlzhasAkhmedyarovComment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;
    private LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name = "task_id")
    private OlzhasAkhmedyarovTask task;
    @ManyToOne
    @JoinColumn(name = "author_id")
    private OlzhasAkhmedyarovUser author;
}
