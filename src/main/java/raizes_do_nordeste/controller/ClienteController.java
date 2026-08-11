package raizes_do_nordeste.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import raizes_do_nordeste.entity.Cliente;
import raizes_do_nordeste.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente cadastrar(@RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }
}