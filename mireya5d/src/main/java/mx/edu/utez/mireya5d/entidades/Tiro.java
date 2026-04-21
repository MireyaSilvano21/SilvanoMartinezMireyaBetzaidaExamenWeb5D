package mx.edu.utez.mireya5d.entidades;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Table(name= "tiro")
@Getter
@Setter
@NoArgsConstructor
public class Tiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id_tiro;
    private int valorDado1;
    private int valorDado2;
    private int suma;
    private  Boolean esGanador;

    @ManyToOne
    @JoinColumn(name ="partida_id")
    private Partida partida;
}
