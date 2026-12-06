package ac.project.aniversario.service;

import ac.project.aniversario.entity.Regalo;
import ac.project.aniversario.repository.RegaloRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegaloService {

    private static final ZoneId ZONA = ZoneId.of("Europe/Madrid");

    private final RegaloRepository regaloRepository;

    @Transactional
    public List<Regalo> listarRegalos() {

        LocalDateTime ahora = LocalDateTime.now(ZONA);

        List<Regalo> regalos = regaloRepository.findAll();

        List<Regalo> desbloqueados = regalos.stream()
                .filter(regalo -> !regalo.isDesbloqueado())
                .filter(regalo -> !ahora.isBefore(regalo.getFechaDesbloqueo()))
                .peek(regalo -> regalo.setDesbloqueado(true))
                .toList();

        if (!desbloqueados.isEmpty()) {
            regaloRepository.saveAll(desbloqueados);
        }

        return regalos;
    }
}