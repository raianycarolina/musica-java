package com.sgp.testes; // Declaração do pacote

import com.sgp.modelos.Musica;

public class Teste { // Definição da classe Teste

    public static void main(String[] args) {
        // Testando o método com uma música não inicializada
        Musica musicaNula = null;
        imprimirMusica(musicaNula);

        // Testando o método com uma música inicializada
        Musica musica = new Musica("Hurry Up Tomorrow - Take Me Back To LA", "The Weeknd", 2024);
        imprimirMusica(musica);

        // Testando o construtor com valores padrão
        Musica musicaPadrao = new Musica();
        System.out.println("\nTestando construtor com valores padrão:");
        imprimirMusica(musicaPadrao);

        // Acesso ao método público
        musica.exibirInformacoes();

        // Acessando o atributo através do getter público
        System.out.println("Álbum (público): " + musica.getAlbum());

        // Modificando o atributo privado através do setter
        musica.setAlbum("Hurry Up Tomorrow");
        System.out.println("Álbum modificado (setter): " + musica.getAlbum());

        // Modificando o ano de lançamento através do setter
        musica.setAnoLancamento(2024);
        System.out.println("Música após modificações: " + musica.toString());
    }

    // Método estático para imprimir informações de uma música
    public static void imprimirMusica(Musica musica) {
        if (musica == null) {
            System.out.println("Música não criada!");
            return;
        }
        System.out.println(musica);
        musica.exibirInformacoes();
    }
}

