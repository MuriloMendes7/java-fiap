package br.com.fiap.entities;

public class Cliente {

    //visibilidade, tipo de dados e atributos
    private String nome;
    private String cpf;
    private int idade;
    private double altura;

    //metodos setters (entradas)
    public void setNome( String nome ){
        this.nome = nome;
    }

    public void setCpf (String cpf ){
        this.cpf = cpf;
    }

    public void setIdade (int idade){
        this.idade = idade;

    }

    public void setAltura (double altura){
        this.altura = altura;
    }
    //metodos getters (retornar/exibir)
    public String getNome(){
        return nome;
    }

    public String getCpf(){
        return cpf;
    }

    public int getIdade(){
        return idade;
    }

    public double getAltura(){
        return altura;
    }
}
