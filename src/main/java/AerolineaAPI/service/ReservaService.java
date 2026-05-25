package AerolineaAPI.service;

import AerolineaAPI.dto.ReservaRequestDTO;
import AerolineaAPI.dto.ReservaResponseDTO;
import AerolineaAPI.model.Reserva;
import AerolineaAPI.repository.PasajeroRepository;
import AerolineaAPI.repository.ReservaRepository;
import AerolineaAPI.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository,
                          PasajeroRepository pasajeroRepository,
                          VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll() {
        return reservaRepository.findAll()
                .stream()
                .map(ReservaResponseDTO::desde)
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO findById(Long id) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null) return null;
        return ReservaResponseDTO.desde(reserva);
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Reserva reserva = new Reserva();
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setClase(dto.getClase());
        reserva.setPasajero(pasajeroRepository.findById(dto.getPasajeroId()).orElse(null));
        reserva.setVuelo(vueloRepository.findById(dto.getVueloId()).orElse(null));
        return ReservaResponseDTO.desde(reservaRepository.save(reserva));
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null) return null;
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setClase(dto.getClase());
        reserva.setPasajero(pasajeroRepository.findById(dto.getPasajeroId()).orElse(null));
        reserva.setVuelo(vueloRepository.findById(dto.getVueloId()).orElse(null));
        return ReservaResponseDTO.desde(reservaRepository.save(reserva));
    }

    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }
}