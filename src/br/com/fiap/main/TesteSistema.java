package br.com.fiap.main;

import br.com.fiap.entities.Colaborador;
import br.com.fiap.entities.Endereco;
import br.com.fiap.entities.Produto;

import javax.swing.*;

public class TesteSistema {

    //String
    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    }
    //int
    static int inteiro(String j) {
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    //double
    static double real(String j){
        return Double.parseDouble(JOptionPane.showInputDialog(j));
    }



    public static void main(String[] args) {

        //instanciar objetos
        // Colaborador
        // String nome, String cpf, int idade, String cargo, double salario
        Colaborador objColaborador = new Colaborador(
                texto("Informações do Colaborador\n Nome"),
                texto("Cpf"),
                inteiro("idade"),
                texto("Cargo"),
                real("Salário")
                );

        //Endereco
        // String logradouro, int numero, String cep, String complemento, String bairro, String cidade, String estado
        Endereco objEndereco = new Endereco(
                texto("Endereço do colaborador\n Logradouro"),
                inteiro("Número"),
                texto("Cep"),
                texto("Complemento"),
                texto("Bairro"),
                texto("cidade"),
                texto("estado")
        );

        objColaborador.setEndereco(objEndereco);



        //Produto
        // int codigo, String tipo, String marca, double preco
        Produto objProduto = new Produto(
                inteiro("Informe o código do produto"),
                texto("Tipo do produto"),
                texto("Marca"),
                real("Preço")
        );

        System.out.println(objProduto);
        System.out.println(objColaborador);

    }
}
