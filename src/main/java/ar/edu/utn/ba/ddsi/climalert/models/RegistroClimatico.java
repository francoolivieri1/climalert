package ar.edu.utn.ba.ddsi.climalert.models;

import ar.edu.utn.ba.ddsi.climalert.models.estados.CondicionClimatica;
import ar.edu.utn.ba.ddsi.climalert.models.estados.CondicionCritica;
import ar.edu.utn.ba.ddsi.climalert.models.estados.CondicionNormal;

import java.time.LocalDateTime;

public class RegistroClimatico {

    private String ubicacion;
    private Double temperatura;
    private Double humedad;
    private String descripcion;
    private LocalDateTime fecha;

    public RegistroClimatico(String ubicacion, Double temperatura, Double humedad, String descripcion) {
        this.ubicacion = ubicacion;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.descripcion = descripcion;
        this.fecha = LocalDateTime.now();
    }

    public CondicionClimatica condicionClimatica() {
        if (temperatura > 35 && humedad > 60) {
            return new CondicionCritica();
        }

        return new CondicionNormal();
    }

    public String detalle() {
        return "Ubicacion: " + ubicacion + "\n"
                + "Temperatura: " + temperatura + "\n"
                + "Humedad: " + humedad + "\n"
                + "Descripcion: " + descripcion + "\n"
                + "Fecha: " + fecha;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public Double getHumedad() {
        return humedad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
}