package mx.edu.utez.mireya5d.repositories;

import mx.edu.utez.mireya5d.entidades.Jugador;
import mx.edu.utez.mireya5d.entidades.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PartidaRepository extends JpaRepository<Partida,Long> {
    List<Partida> findByJugadorOrderByFechaDesc(Jugador jugador);
}
