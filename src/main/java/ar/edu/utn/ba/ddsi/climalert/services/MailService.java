package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.models.AlertaClimatica;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    public void enviarMail(AlertaClimatica alerta) {
        System.out.println("Enviando mail a: admin@clima.com");
        System.out.println("Enviando mail a: emergencias@clima.com");
        System.out.println("Enviando mail a: meteorologia@clima.com");

        System.out.println("Detalle del mail:");
        System.out.println(alerta.detalle());
    }
}
