package mx.edu.utez.mireya5d.controller;


import mx.edu.utez.mireya5d.dto.IniciarPartidaDTO;
import mx.edu.utez.mireya5d.dto.RecargarSaldoDTO;
import mx.edu.utez.mireya5d.entidades.Jugador;
import mx.edu.utez.mireya5d.entidades.Partida;
import mx.edu.utez.mireya5d.entidades.Tiro;
import mx.edu.utez.mireya5d.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/juego")
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    @PostMapping("/iniciar-partida")
    public ResponseEntity<Partida> iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        Partida partida = juegoService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
        return ResponseEntity.ok(partida);
    }

    @PostMapping("/realizar-tiro/{partidaId}")
    public ResponseEntity<Tiro> realizarTiro(@PathVariable Long partidaId) {
        Tiro tiro = juegoService.realizarTiro(partidaId);
        return ResponseEntity.ok(tiro);
    }

    @PostMapping("/finalizar-partida/{partidaId}")
    public ResponseEntity<Partida> finalizarPartidaManual(@PathVariable Long partidaId) {
        Partida partida = juegoService.finalizarPartidaManual(partidaId);
        return ResponseEntity.ok(partida);
    }

    @PostMapping("/recargar-saldo")
    public ResponseEntity<Jugador> recargarSaldo(@RequestBody RecargarSaldoDTO dto) {
        Jugador jugador = juegoService.recargarSaldo(dto.getJugadorId(), dto.getMonto());
        return ResponseEntity.ok(jugador);
    }


}