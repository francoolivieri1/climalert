package ar.edu.utn.ba.ddsi.climalert.models;

import java.time.LocalDateTime;

public class AlertaClimatica {

    private RegistroClimatico registroClimatico;
    private LocalDateTime fecha;

    public AlertaClimatica(RegistroClimatico registroClimatico) {
        this.registroClimatico = registroClimatico;
        this.fecha = LocalDateTime.now();
    }

    public String detalle() {
        return "Alerta climatica detectada\n\n"
                + registroClimatico.detalle();
    }

    public RegistroClimatico getRegistroClimatico() {
        return registroClimatico;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
}