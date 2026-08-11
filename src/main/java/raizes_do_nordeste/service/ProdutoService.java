package raizes_do_nordeste.service;

import java.util.List;

import org.springframework.stereotype.Service;

import raizes_do_nordeste.entity.Produto;
import raizes_do_nordeste.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }
}