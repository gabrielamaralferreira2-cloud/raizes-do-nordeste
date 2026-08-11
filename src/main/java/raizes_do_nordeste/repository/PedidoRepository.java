package raizes_do_nordeste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import raizes_do_nordeste.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}