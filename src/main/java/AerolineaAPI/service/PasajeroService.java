package AerolineaAPI.service;

import AerolineaAPI.model.Pasajero;
import AerolineaAPI.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    public List<Pasajero> findAll() {
        return pasajeroRepository.findAll();
    }

    public Pasajero findById(Long id) {
        return pasajeroRepository.findById(id).orElse(null);
    }

    public Pasajero save(Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }

    public Pasajero update(Long id, Pasajero datos) {
        Pasajero pasajero = pasajeroRepository.findById(id).orElse(null);
        if (pasajero == null) return null;
        pasajero.setNombre(datos.getNombre());
        pasajero.setApellido(datos.getApellido());
        pasajero.setDocumento(datos.getDocumento());
        pasajero.setEmail(datos.getEmail());
        return pasajeroRepository.save(pasajero);
    }

    public void delete(Long id) {
        pasajeroRepository.deleteById(id);
    }
}