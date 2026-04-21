package mx.edu.utez.mireya5d.dto;

public class IniciarPartidaDTO {
    private Long jugadorId;
    private Double apuesta;
    
    public Long getJugadorId() { return jugadorId; }
    public void setJugadorId(Long jugadorId) { this.jugadorId = jugadorId; }
    
    public Double getApuesta() { return apuesta; }
    public void setApuesta(Double apuesta) { this.apuesta = apuesta; }
}
