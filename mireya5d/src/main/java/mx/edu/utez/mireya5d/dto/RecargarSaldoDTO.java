package mx.edu.utez.mireya5d.dto;

public class RecargarSaldoDTO {
    private Long jugadorId;
    private Double monto;
    
    public Long getJugadorId() { return jugadorId; }
    public void setJugadorId(Long jugadorId) { this.jugadorId = jugadorId; }
    
    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
}

