package ar.edu.utn.ba.ddsi.climalert.models.estados;

import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.services.AlertaService;

public class CondicionNormal implements CondicionClimatica {

    @Override
    public void procesar(RegistroClimatico registro, AlertaService alertaService) {
        System.out.println("El clima no cumple condiciones de alerta");
    }
}
