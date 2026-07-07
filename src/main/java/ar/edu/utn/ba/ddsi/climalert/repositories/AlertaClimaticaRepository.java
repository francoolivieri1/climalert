package ar.edu.utn.ba.ddsi.climalert.repositories;

import ar.edu.utn.ba.ddsi.climalert.models.AlertaClimatica;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AlertaClimaticaRepository {

    private List<AlertaClimatica> alertas = new ArrayList<>();

    public void guardar(AlertaClimatica alertaClimatica) {
        alertas.add(alertaClimatica);
    }

    public List<AlertaClimatica> obtenerTodas() {
        return alertas;
    }
}