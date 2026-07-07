package ar.edu.utn.ba.ddsi.climalert.clients;

import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import org.springframework.stereotype.Component;

@Component
public class WeatherApiClient {

    public RegistroClimatico obtenerClimaActual() {
        return new RegistroClimatico(
                "CABA",
                38.0,
                75.0,
                "Calor extremo"
        );
    }
}
