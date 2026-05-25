package AerolineaAPI.service;

import AerolineaAPI.model.Vuelo;
import AerolineaAPI.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VueloService {

    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Vuelo findById(Long id) {
        return vueloRepository.findById(id).orElse(null);
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo update(Long id, Vuelo datos) {
        Vuelo vuelo = vueloRepository.findById(id).orElse(null);
        if (vuelo == null) return null;
        vuelo.setOrigen(datos.getOrigen());
        vuelo.setDestino(datos.getDestino());
        vuelo.setFechaHora(datos.getFechaHora());
        vuelo.setEstado(datos.getEstado());
        return vueloRepository.save(vuelo);
    }

    public void delete(Long id) {
        vueloRepository.deleteById(id);
    }
}