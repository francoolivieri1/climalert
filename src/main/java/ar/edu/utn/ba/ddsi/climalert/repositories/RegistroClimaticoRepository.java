package ar.edu.utn.ba.ddsi.climalert.repositories;

import ar.edu.utn.ba.ddsi.climalert.models.RegistroClimatico;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RegistroClimaticoRepository {

    private List<RegistroClimatico> registros = new ArrayList<>();

    public void guardar(RegistroClimatico registroClimatico) {
        registros.add(registroClimatico);
    }

    public RegistroClimatico obtenerUltimo() {
        if (registros.isEmpty()) {
            return null;
        }

        return registros.get(registros.size() - 1);
    }

    public List<RegistroClimatico> obtenerTodos() {
        return registros;
    }
}