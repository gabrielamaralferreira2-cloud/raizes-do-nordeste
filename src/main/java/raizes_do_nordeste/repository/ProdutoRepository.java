package raizes_do_nordeste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import raizes_do_nordeste.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}