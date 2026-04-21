package mx.edu.utez.mireya5d.service;


import mx.edu.utez.mireya5d.entidades.EstadoPartida;
import mx.edu.utez.mireya5d.entidades.Jugador;
import mx.edu.utez.mireya5d.entidades.Partida;
import mx.edu.utez.mireya5d.entidades.Tiro;
import mx.edu.utez.mireya5d.repositories.JugadorRepository;
import mx.edu.utez.mireya5d.repositories.PartidaRepository;
import mx.edu.utez.mireya5d.repositories.TiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class JuegoService {
    
    @Autowired
    private JugadorRepository jugadorRepository;
    
    @Autowired
    private PartidaRepository partidaRepository;
    
    @Autowired
    private TiroRepository tiroRepository;
    
    private Random random = new Random();
    
    @Transactional
    public Partida iniciarPartida(Long jugadorId, Double apuesta) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
            .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        
        if (!jugador.getActivo()) {
            throw new RuntimeException("El jugador no está activo");
        }
        
        if (jugador.getSaldo() < apuesta) {
            throw new RuntimeException("Saldo insuficiente");
        }
        
        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);
        
        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);
        
        return partidaRepository.save(partida);
    }
    
    @Transactional
    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
            .orElseThrow(() -> new RuntimeException("Partida no encontrada"));
        
        if (partida.getEstado() != EstadoPartida.EN_JUEGO) {
            throw new RuntimeException("La partida no está en juego");
        }
        
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;
        
        boolean esGanador = false;
        boolean finalizarPartida = false;
        
        if (suma == 7 || suma == 11) {
            esGanador = true;
            finalizarPartida = true;
        } else if (suma == 2 || suma == 3 || suma == 12) {
            esGanador = false;
            finalizarPartida = true;
        }
        
        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);
        tiro.setEsGanador(esGanador);
        
        if (finalizarPartida) {
            partida.setEstado(EstadoPartida.FINALIZADA);
            
            if (esGanador) {
                Jugador jugador = partida.getJugador();
                jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
                jugadorRepository.save(jugador);
            }
            
            partidaRepository.save(partida);
        }
        
        return tiroRepository.save(tiro);
    }
    
    @Transactional
    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
            .orElseThrow(() -> new RuntimeException("Partida no encontrada"));
        
        if (partida.getEstado() == EstadoPartida.FINALIZADA) {
            throw new RuntimeException("La partida ya está finalizada");
        }
        
        partida.setEstado(EstadoPartida.FINALIZADA);
        return partidaRepository.save(partida);
    }
    
    @Transactional
    public Jugador recargarSaldo(Long jugadorId, Double monto) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
            .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        
        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }
    

}