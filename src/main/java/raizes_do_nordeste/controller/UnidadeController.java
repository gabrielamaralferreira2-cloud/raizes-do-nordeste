package raizes_do_nordeste.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import raizes_do_nordeste.entity.Unidade;
import raizes_do_nordeste.service.UnidadeService;

@RestController
@RequestMapping("/unidades")
public class UnidadeController {

    private final UnidadeService unidadeService;

    public UnidadeController(UnidadeService unidadeService) {
        this.unidadeService = unidadeService;
    }

    @PostMapping
    public Unidade cadastrar(@RequestBody Unidade unidade) {
        return unidadeService.salvar(unidade);
    }

    @GetMapping
    public List<Unidade> listar() {
        return unidadeService.listar();
    }
}