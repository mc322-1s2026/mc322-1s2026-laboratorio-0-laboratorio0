package com.laboratorio0;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Usuario {
    private final String nomeUsuario; // 'final' = imutabilidade
    private final String email;

    // Regex  config:
    private static final String EMAIL_REGEX = "^[^@]+@[^@]+\\.[^@]+$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public Usuario(String nomeUsuario, String email) {
        // FAIL-FAST: O porteiro barra o lixo antes de entrar na Heap
        if (nomeUsuario == null || nomeUsuario.isBlank()) {
            throw new RuntimeException("Usuário não pode ser vazio.");
        }
        if (email == null || !isEmailValid(email)) {
            throw new RuntimeException("Email inválido.");
        }

        // 'this' aponta para a "caixa" (atributo) do objeto que está nascendo
        this.nomeUsuario = nomeUsuario;
        this.email = email;
    }

    public String getNomeUsuario() { return nomeUsuario; }
    public String getEmail() { return email; }

    private static boolean isEmailValid(String email) {
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }
}
