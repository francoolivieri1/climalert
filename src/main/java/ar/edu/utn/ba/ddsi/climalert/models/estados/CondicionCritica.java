package ar.edu.utn.ba.ddsi.climalert.models.estados;

import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.services.AlertaService;

public class CondicionCritica implements CondicionClimatica {

    @Override
    public void procesar(RegistroClimatico registro, AlertaService alertaService) {
        alertaService.generarAlerta(registro);
    }
}