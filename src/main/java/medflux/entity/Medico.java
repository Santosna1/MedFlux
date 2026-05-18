package medflux.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicos")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String crm;

    private String especialidade;
}