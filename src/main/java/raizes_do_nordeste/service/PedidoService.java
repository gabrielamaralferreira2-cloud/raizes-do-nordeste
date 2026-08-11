package raizes_do_nordeste.service;

import java.util.List;

import org.springframework.stereotype.Service;

import raizes_do_nordeste.entity.Pedido;
import raizes_do_nordeste.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // Salvar um novo pedido
    public Pedido salvar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // Listar todos os pedidos
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    // Atualizar o status de um pedido
    public Pedido atualizarStatus(Long id, String status) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedido.setStatus(status);

        return pedidoRepository.save(pedido);
    }
}