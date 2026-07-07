package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.clients.WeatherApiClient;
import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.repositories.RegistroClimaticoRepository;
import org.springframework.stereotype.Service;

@Service
public class ClimaService {

    private WeatherApiClient weatherApiClient;
    private RegistroClimaticoRepository registroClimaticoRepository;

    public ClimaService(WeatherApiClient weatherApiClient,
                        RegistroClimaticoRepository registroClimaticoRepository) {
        this.weatherApiClient = weatherApiClient;
        this.registroClimaticoRepository = registroClimaticoRepository;
    }

    public void obtenerYGuardarClima() {
        RegistroClimatico registro = weatherApiClient.obtenerClimaActual();

        registroClimaticoRepository.guardar(registro);

        System.out.println("Se guardo un nuevo registro climatico");
        System.out.println(registro.detalle());
    }
}