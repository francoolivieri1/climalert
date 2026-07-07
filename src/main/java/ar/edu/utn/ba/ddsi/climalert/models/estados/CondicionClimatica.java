package ar.edu.utn.ba.ddsi.climalert.models.estados;

import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.services.AlertaService;

public interface CondicionClimatica {

    void procesar(RegistroClimatico registro, AlertaService alertaService);

}
