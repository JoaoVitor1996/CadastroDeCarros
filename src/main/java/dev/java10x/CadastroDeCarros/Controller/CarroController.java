package dev.java10x.CadastroDeCarros.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class CarroController {

    @GetMapping("/boasvindas")
    public String BoasDeCarro() {
        return "Boas de Carro";
    }



}
