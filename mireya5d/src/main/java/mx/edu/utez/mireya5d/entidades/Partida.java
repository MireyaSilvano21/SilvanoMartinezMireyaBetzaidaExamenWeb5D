package mx.edu.utez.mireya5d.entidades;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name= "partida")
@Getter
@Setter
@NoArgsConstructor
public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id_partida;
    private LocalDateTime fecha;
    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    @ManyToOne
    @JoinColumn(name ="user_id")
    private Jugador jugador;

    private double apuesta;


}
