package dev.java10x.CadastroDeCarros.CarroModel;

import jakarta.persistence.*;

//Entity transforma uma classe comum em uma entidade no db
// JPA = JAVA PERSISTENCE API
@Entity
@Table(name = "tb_cadastro")
public class CarroModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String marca;

    private String modelo;

    @Column(unique = true)
    private String placa;

    private String cor
            ;
    private int anoFabricacao;

    private int anoModelo;

    public CarroModel() {
    }

    public CarroModel(String marca, String modelo, String placa, String cor, int anoFabricacao, int anoModelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.cor = cor;
        this.anoFabricacao = anoFabricacao;
        this.anoModelo = anoModelo;
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public int getAnoModelo() {
        return anoModelo;
    }

    public void setAnoModelo(int anoModelo) {
        this.anoModelo = anoModelo;
    }
}

