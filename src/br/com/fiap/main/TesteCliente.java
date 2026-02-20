package br.com.fiap.main;

import br.com.fiap.entities.Cliente;

public class TesteCliente {

    public static void main(String[] args) {


        // instanciar objeto
        Cliente objCliente = new Cliente();



        // entradas
        objCliente.setNome("Murilo");
        objCliente.setCpf("777.777.777.77");
        objCliente.setIdade(19);
        objCliente.setAltura(1.70);

        System.out.println(
                "Nome: " + objCliente.getNome() +
                "\nCpf: " + objCliente.getCpf() +
                "\nIdade: " + objCliente.getIdade() +
                "\nAltura: " + objCliente.getAltura()
        );

    }
}
