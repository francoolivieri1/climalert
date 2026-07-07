package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.models.AlertaClimatica;
import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import ar.edu.utn.ba.ddsi.climalert.repositories.AlertaClimaticaRepository;
import ar.edu.utn.ba.ddsi.climalert.repositories.RegistroClimaticoRepository;
import org.springframework.stereotype.Service;

@Service
public class AlertaService {

    private RegistroClimaticoRepository registroClimaticoRepository;
    private AlertaClimaticaRepository alertaClimaticaRepository;
    private MailService mailService;

    public AlertaService(RegistroClimaticoRepository registroClimaticoRepository,
                         AlertaClimaticaRepository alertaClimaticaRepository,
                         MailService mailService) {
        this.registroClimaticoRepository = registroClimaticoRepository;
        this.alertaClimaticaRepository = alertaClimaticaRepository;
        this.mailService = mailService;
    }

    public void procesarUltimoClima() {
        RegistroClimatico registro = registroClimaticoRepository.obtenerUltimo();

        if (registro == null) {
            System.out.println("No hay registros climaticos para analizar");
            return;
        }

        registro.condicionClimatica().procesar(registro, this);
    }

    public void generarAlerta(RegistroClimatico registro) {
        AlertaClimatica alerta = new AlertaClimatica(registro);

        alertaClimaticaRepository.guardar(alerta);
        mailService.enviarMail(alerta);

        System.out.println("Se genero una alerta climatica");
    }
}