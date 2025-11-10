package com.techflow.model;

import java.util.Objects;

/**
 * Classe que representa um usuário do sistema.
 * Contém informações de autenticação e perfil.
 */
public class User {

    private String username;
    private String password;
    private String fullName;
    private Role role;

    /**
     * Enumeração para papéis de usuários
     */
    public enum Role {
        ADMIN("Administrador"),
        MANAGER("Gerente"),
        DEVELOPER("Desenvolvedor");

        private final String displayName;

        Role(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    /**
     * Construtor completo
     */
    public User(String username, String password, String fullName, Role role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    // Getters e Setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    /**
     * Valida se o username é válido
     */
    public static boolean isValidUsername(String username) {
        return username != null &&
                username.length() >= 3 &&
                username.matches("[a-zA-Z0-9_]+");
    }

    /**
     * Valida se a senha atende aos requisitos mínimos
     */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }

    @Override
    public String toString() {
        return String.format("User[username='%s', fullName='%s', role=%s]",
                username, fullName, role.getDisplayName());
    }
}