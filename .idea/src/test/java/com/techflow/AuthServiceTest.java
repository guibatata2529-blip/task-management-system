package com.techflow.service;

import com.techflow.model.User;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Serviço de autenticação e gerenciamento de usuários.
 * Implementa login, logout e validação de credenciais.
 */
public class AuthService {

    private final Map<String, User> users;
    private User currentUser;

    public AuthService() {
        this.users = new HashMap<>();
        initializeDefaultUsers();
    }

    /**
     * Inicializa usuários padrão do sistema
     */
    private void initializeDefaultUsers() {
        registerUser("admin", "admin123", "Administrador Sistema", User.Role.ADMIN);
        registerUser("gerente", "gerente123", "João Silva", User.Role.MANAGER);
        registerUser("dev", "dev123", "Maria Santos", User.Role.DEVELOPER);
    }

    /**
     * Registra um novo usuário no sistema
     */
    public User registerUser(String username, String password, String fullName, User.Role role) {
        if (!User.isValidUsername(username)) {
            throw new IllegalArgumentException(
                    "Username inválido. Use apenas letras, números e underscore (mínimo 3 caracteres)");
        }

        if (!User.isValidPassword(password)) {
            throw new IllegalArgumentException(
                    "Senha inválida. Deve ter no mínimo 6 caracteres");
        }

        if (users.containsKey(username)) {
            throw new IllegalArgumentException("Username já existe: " + username);
        }

        User user = new User(username, password, fullName, role);
        users.put(username, user);
        return user;
    }

    /**
     * Realiza login de um usuário
     */
    public boolean login(String username, String password) {
        if (username == null || password == null) {
            return false;
        }

        User user = users.get(username);

        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return true;
        }

        return false;
    }

    /**
     * Realiza logout do usuário atual
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Retorna o usuário atualmente logado
     */
    public Optional<User> getCurrentUser() {
        return Optional.ofNullable(currentUser);
    }

    /**
     * Verifica se há um usuário logado
     */
    public boolean isAuthenticated() {
        return currentUser != null;
    }

    /**
     * Verifica se o usuário atual tem uma determinada permissão
     */
    public boolean hasRole(User.Role role) {
        return currentUser != null && currentUser.getRole() == role;
    }

    /**
     * Verifica se o usuário atual é administrador
     */
    public boolean isAdmin() {
        return hasRole(User.Role.ADMIN);
    }

    /**
     * Busca um usuário por username
     */
    public Optional<User> getUserByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }

    /**
     * Atualiza a senha de um usuário
     */
    public boolean updatePassword(String username, String oldPassword, String newPassword) {
        User user = users.get(username);

        if (user == null) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        if (!user.getPassword().equals(oldPassword)) {
            return false;
        }

        if (!User.isValidPassword(newPassword)) {
            throw new IllegalArgumentException("Nova senha inválida");
        }

        user.setPassword(newPassword);
        return true;
    }

    /**
     * Remove um usuário (apenas admin)
     */
    public boolean removeUser(String username) {
        if (!isAdmin()) {
            throw new SecurityException("Apenas administradores podem remover usuários");
        }

        if (username.equals("admin")) {
            throw new IllegalArgumentException("Não é possível remover o usuário admin");
        }

        return users.remove(username) != null;
    }

    /**
     * Retorna o total de usuários registrados
     */
    public int getUserCount() {
        return users.size();
    }
}