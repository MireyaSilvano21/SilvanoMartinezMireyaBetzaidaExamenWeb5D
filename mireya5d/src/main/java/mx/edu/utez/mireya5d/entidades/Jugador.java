package mx.edu.utez.mireya5d.entidades;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Table(name= "jugador")
@Getter
@Setter
@NoArgsConstructor
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id_jugador;
    private String nombre;
    private double saldo;
    private Boolean Activo;

}