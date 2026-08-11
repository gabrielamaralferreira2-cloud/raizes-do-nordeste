package raizes_do_nordeste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import raizes_do_nordeste.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
