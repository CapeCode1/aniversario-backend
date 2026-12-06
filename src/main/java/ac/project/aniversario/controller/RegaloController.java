package ac.project.aniversario.controller;

import ac.project.aniversario.entity.Regalo;
import ac.project.aniversario.service.RegaloService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/regalos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class RegaloController {

    private final RegaloService regaloService;

    @GetMapping
    public List<Regalo> listarRegalos() {
        return regaloService.listarRegalos();
    }
}