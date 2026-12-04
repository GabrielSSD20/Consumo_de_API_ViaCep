package org.example;

import br.edu.fatecpg.model.Endereco;
import br.edu.fatecpg.service.ViaCepService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ViaCepService service = new ViaCepService();

        List<Endereco> historico = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {

        System.out.println("Consultas de CEP\n\n" +
                            "1- Consultar\n"+
                            "2- Ver histórico\n" +
                            "3- Apagar Histórico de consultas\n"+
                             "0- Sair");


         opcao = scanner.nextInt();
        // daqui pra baixo vem o menu...
        switch (opcao){
        case 1:
        scanner.nextLine();

        System.out.println("Digite o CEP:");
        String cep = scanner.nextLine();

        try {
            Endereco endereco = service.consultar(cep);

            if (endereco != null) {

                historico.add(endereco);

                System.out.println("CEP: " + endereco.getCep());
                System.out.println("Logradouro: " + endereco.getLogradouro());
                System.out.println("Bairro: " + endereco.getBairro());
                System.out.println("Localidade: " + endereco.getLocalidade());
                System.out.println("UF: " + endereco.getUf());

            } else {

                System.out.println("CEP não encontrado!");
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        }

        break;

            case 2:

                if (historico.isEmpty()) {
                    System.out.println("Nenhuma consulta realizada.");
                } else {
                    for (Endereco endereco : historico) {

                        System.out.println("CEP: " + endereco.getCep());
                        System.out.println("Logradouro: " + endereco.getLogradouro());
                        System.out.println("Bairro: " + endereco.getBairro());
                        System.out.println("Localidade: " + endereco.getLocalidade());
                        System.out.println("UF: " + endereco.getUf());
                        System.out.println("------------------");
                    }
                }

                break;




            case 3:

                if (historico.isEmpty()) {
                    System.out.println("O histórico já está vazio.");
                } else {
                    historico.clear();
                    System.out.println("Histórico apagado com sucesso!");
                }

                break;


            case 0:

                System.out.println("Saindo...");

                break;

            default:

                System.out.println("Digitou errado bro");

                break;
    }

    }

    }
}