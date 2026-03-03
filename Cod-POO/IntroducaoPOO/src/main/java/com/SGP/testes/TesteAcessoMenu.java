```java
package com.sgp.testes;

import java.util.Scanner;

import com.sgp.modelos.Musica;
import com.sgp.util.Validacoes;

public class TesteAcessoMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Musica musica = new Musica("Hurry Up Tomorrow", "The Weeknd", 2024);
        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(musica.toString());
                    break;
                case 2:
                    alterarAlbum(musica, scanner);
                    break;
                case 3:
                    alterarAnoLancamento(musica, scanner);
                    break;
                case 4:
                    musica.exibirInformacoes();
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados da música");
        System.out.println("2. Alterar álbum");
        System.out.println("3. Alterar ano de lançamento");
        System.out.println("4. Mostrar informações");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarAlbum(Musica musica, Scanner scanner) {
        System.out.print("Digite o novo álbum: ");
        String novoAlbum = scanner.nextLine();
        if (Validacoes.nomeValido(novoAlbum)) {
            musica.setAlbum(novoAlbum);
            System.out.println("Álbum alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroNome(novoAlbum));
        }
    }

    public static void alterarAnoLancamento(Musica musica, Scanner scanner) {
        System.out.print("Digite o novo ano de lançamento: ");
        try {
            int novoAno = Integer.parseInt(scanner.nextLine());
            if (Validacoes.idadeValida(novoAno)) {
                musica.setAnoLancamento(novoAno);
                System.out.println("Ano de lançamento alterado com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroIdade(novoAno));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        }
    }

}
```

