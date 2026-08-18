package model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "otlords")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class user {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double totalOtHours;
    private Double totalNdotHours;
    private Double totalLwopHours;
}
