package com.sgp.util;

public class Validacoes {

    private Validacoes() {
        // Construtor privado para evitar instância
    }

    public static boolean nomeValido(String nome) {
        return !(nome == null || nome.trim().isEmpty() || nome.matches(".*\\d+.*"));
    }

    public static String mensagemErroNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio!";
        } else if (nome.matches(".*\\d+.*")) {
            return "Erro: O nome não pode conter números!";
        }
        return "";
    }

    public static boolean anoValido(int ano) {
        return ano >= 1900 && ano <= 2100;
    }

    public static String mensagemErroAno(int ano) {
        if (ano < 1900) {
            return "Erro: O ano de lançamento não pode ser anterior a 1900!";
        } else if (ano > 2100) {
            return "Erro: Ano de lançamento inválido!";
        }
        return "";
    }
}
