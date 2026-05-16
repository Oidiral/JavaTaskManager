package kz.olzhas.taskmanager.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OlzhasAkhmedyarovTask {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    @ManyToOne
    @JoinColumn(name = "project_id")
    private OlzhasAkhmedyarovProject project;
    @ManyToOne
    @JoinColumn(name = "assignee_id")
    private OlzhasAkhmedyarovUser assignee;
}
