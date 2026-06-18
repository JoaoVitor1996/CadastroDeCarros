package dev.java10x.CadastroDeCarros.Clientes;

import dev.java10x.CadastroDeCarros.Carros.CarroModel.CarroModel;
import jakarta.persistence.*;


@Entity
@Table (name = "tb_clientes")

public class ClientesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String cpf;

    @Column(unique = true)
    private String cnh;

    @Column(unique = true)
    private String email;

    private String telefone;

    private CarroModel carro;
}
