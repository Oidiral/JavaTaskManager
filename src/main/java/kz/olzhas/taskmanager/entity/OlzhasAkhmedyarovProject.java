package kz.olzhas.taskmanager.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "projects")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OlzhasAkhmedyarovProject {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private OlzhasAkhmedyarovUser owner;
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<OlzhasAkhmedyarovTask> tasks;
}
