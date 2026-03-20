package br.com.fiap.entities;

import java.awt.font.FontRenderContext;

public class Colaborador {

    // visibilidade, tipo de dados e atributos
    private String nome;
    private String cpf;
    private int idade;
    private String cargo;
    private double salario;
    private Endereco endereco;

    //metodo construtor com parametro vazio
    public Colaborador(){
    }

    //metodo construtor com parametro cheio sem atributo de referencia
    public Colaborador(String nome, String cpf, int idade, String cargo, double salario){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.cargo = cargo;
        this.salario = salario;
    }

    //setters e getters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    //toString

    @Override
    public String toString() {
        return "\nColaborador{" +
                "\nnome='" + nome + '\'' +
                "\ncpf='" + cpf + '\'' +
                "\nidade=" + idade +
                "\ncargo='" + cargo + '\'' +
                "\nsalario=" + salario + endereco;
    }
}
