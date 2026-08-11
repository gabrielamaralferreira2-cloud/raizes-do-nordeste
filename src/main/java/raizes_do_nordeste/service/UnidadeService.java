package raizes_do_nordeste.service;

import java.util.List;

import org.springframework.stereotype.Service;

import raizes_do_nordeste.entity.Unidade;
import raizes_do_nordeste.repository.UnidadeRepository;

@Service
public class UnidadeService {

    private final UnidadeRepository unidadeRepository;

    public UnidadeService(UnidadeRepository unidadeRepository) {
        this.unidadeRepository = unidadeRepository;
    }

    public Unidade salvar(Unidade unidade) {
        return unidadeRepository.save(unidade);
    }

    public List<Unidade> listar() {
        return unidadeRepository.findAll();
    }
}