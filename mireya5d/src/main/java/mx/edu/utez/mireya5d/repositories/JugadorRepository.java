package mx.edu.utez.mireya5d.repositories;

import mx.edu.utez.mireya5d.entidades.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Long>{
}
