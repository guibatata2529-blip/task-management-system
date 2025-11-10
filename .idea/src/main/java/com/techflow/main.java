package com.techflow;

import com.techflow.model.Task;
import com.techflow.model.User;
import com.techflow.repository.TaskRepository;
import com.techflow.service.AuthService;
import com.techflow.service.TaskService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Classe principal da aplicação - Interface Console
 * Sistema de Gerenciamento de Tarefas - TechFlow Solutions
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static AuthService authService;
    private static TaskService taskService;

    public static void main(String[] args) {
        initializeServices();
        printWelcome();

        // Loop principal da aplicação
        while (true) {
            if (!authService.isAuthenticated()) {
                if (!performLogin()) {
                    continue;
                }
            }

            showMainMenu();
            int option = readIntOption();

            if (!processMenuOption(option)) {
                break;
            }
        }

        System.out.println("\n👋 Obrigado por usar o Sistema TechFlow! Até logo!");
        scanner.close();
    }

    /**
     * Inicializa os serviços da aplicação
     */
    private static void initializeServices() {
        TaskRepository taskRepository = new TaskRepository();
        taskService = new TaskService(taskRepository);
        authService = new AuthService();

        // Cria algumas tarefas de exemplo
        createSampleTasks();
    }

    /**
     * Cria tarefas de demonstração
     */
    private static void createSampleTasks() {
        Task task1 = taskService.createTask(
                "Implementar autenticação",
                "Criar sistema de login para usuários",
                Task.Priority.ALTA
        );
        task1.setDeadline(LocalDateTime.now().plusDays(2));
        taskService.assignTask(task1.getId(), "dev");

        Task task2 = taskService.createTask(
                "Configurar banco de dados",
                "Configurar PostgreSQL e criar schema inicial",
                Task.Priority.ALTA
        );
        taskService.updateTaskStatus(task2.getId(), Task.Status.IN_PROGRESS);

        Task task3 = taskService.createTask(
                "Documentar API",
                "Criar documentação completa da API REST",
                Task.Priority.MEDIA
        );
    }

    /**
     * Exibe mensagem de boas-vindas
     */
    private static void printWelcome() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GERENCIAMENTO DE TAREFAS - TECHFLOW      ║");
        System.out.println("║              Versão 2.0 - Novembro 2025                ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Realiza o processo de login
     */
    private static boolean performLogin() {
        System.out.println("\n🔐 === LOGIN ===");
        System.out.println("Usuários disponíveis: admin/admin123, gerente/gerente123, dev/dev123");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (authService.login(username, password)) {
            Optional<User> user = authService.getCurrentUser();
            System.out.println("\n✅ Login realizado com sucesso!");
            user.ifPresent(u -> System.out.println("Bem-vindo(a), " + u.getFullName() +
                    " (" + u.getRole().getDisplayName() + ")"));
            return true;
        } else {
            System.out.println("\n❌ Credenciais inválidas!");
            return false;
        }
    }

    /**
     * Exibe o menu principal
     */
    private static void showMainMenu() {
        Optional<User> currentUser = authService.getCurrentUser();
        System.out.println("\n" + "=".repeat(60));
        currentUser.ifPresent(u -> System.out.println("Usuário: " + u.getFullName() +
                " | Role: " + u.getRole().getDisplayName()));
        System.out.println("=".repeat(60));
        System.out.println("1. 📋 Listar todas as tarefas");
        System.out.println("2. ➕ Criar nova tarefa");
        System.out.println("3. 🔄 Atualizar status de tarefa");
        System.out.println("4. 👤 Atribuir tarefa a usuário");
        System.out.println("5. ⏰ Definir prazo para tarefa");
        System.out.println("6. 📊 Ver estatísticas");
        System.out.println("7. 🔔 Ver notificações (prazos próximos)");
        System.out.println("8. 🚪 Logout");
        System.out.println("9. ❌ Sair");
        System.out.print("\nEscolha uma opção: ");
    }

    /**
     * Processa a opção do menu escolhida
     */
    private static boolean processMenuOption(int option) {
        System.out.println();

        switch (option) {
            case 1:
                listAllTasks();
                break;
            case 2:
                createNewTask();
                break;
            case 3:
                updateTaskStatus();
                break;
            case 4:
                assignTaskToUser();
                break;
            case 5:
                setTaskDeadline();
                break;
            case 6:
                showStatistics();
                break;
            case 7:
                showNotifications();
                break;
            case 8:
                authService.logout();
                System.out.println("✅ Logout realizado com sucesso!");
                break;
            case 9:
                return false;
            default:
                System.out.println("❌ Opção inválida!");
        }

        return true;
    }

    /**
     * Lista todas as tarefas
     */
    private static void listAllTasks() {
        List<Task> tasks = taskService.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("📭 Nenhuma tarefa encontrada.");
            return;
        }

        System.out.println("📋 === LISTA DE TAREFAS ===\n");

        for (Task task : tasks) {
            printTaskDetails(task);
        }
    }

    /**
     * Cria uma nova tarefa
     */
    private static void createNewTask() {
        System.out.println("➕ === CRIAR NOVA TAREFA ===");

        System.out.print("Título: ");
        String title = scanner.nextLine();

        System.out.print("Descrição: ");
        String description = scanner.nextLine();

        System.out.println("Prioridade (1-Alta, 2-Média, 3-Baixa): ");
        int priorityOption = readIntOption();

        Task.Priority priority = Task.Priority.MEDIA;
        switch (priorityOption) {
            case 1: priority = Task.Priority.ALTA; break;
            case 2: priority = Task.Priority.MEDIA; break;
            case 3: priority = Task.Priority.BAIXA; break;
        }

        try {
            Task task = taskService.createTask(title, description, priority);
            System.out.println("\n✅ Tarefa criada com sucesso!");
            printTaskDetails(task);
        } catch (Exception e) {
            System.out.println("❌ Erro ao criar tarefa: " + e.getMessage());
        }
    }

    /**
     * Atualiza o status de uma tarefa
     */
    private static void updateTaskStatus() {
        listAllTasks();

        System.out.print("\nID da tarefa: ");
        String taskId = scanner.nextLine();

        System.out.println("Novo status (1-A Fazer, 2-Em Progresso, 3-Concluído): ");
        int statusOption = readIntOption();

        Task.Status status = Task.Status.TODO;
        switch (statusOption) {
            case 1: status = Task.Status.TODO; break;
            case 2: status = Task.Status.IN_PROGRESS; break;
            case 3: status = Task.Status.DONE; break;
        }

        try {
            Task task = taskService.updateTaskStatus(taskId, status);
            System.out.println("\n✅ Status atualizado com sucesso!");
            printTaskDetails(task);
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    /**
     * Atribui uma tarefa a um usuário
     */
    private static void assignTaskToUser() {
        listAllTasks();

        System.out.print("\nID da tarefa: ");
        String taskId = scanner.nextLine();

        System.out.print("Username do responsável: ");
        String username = scanner.nextLine();

        try {
            Task task = taskService.assignTask(taskId, username);
            System.out.println("\n✅ Tarefa atribuída com sucesso!");
            printTaskDetails(task);
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    /**
     * Define prazo para uma tarefa
     */
    private static void setTaskDeadline() {
        listAllTasks();

        System.out.print("\nID da tarefa: ");
        String taskId = scanner.nextLine();

        System.out.print("Prazo em dias a partir de hoje: ");
        int days = readIntOption();

        LocalDateTime deadline = LocalDateTime.now().plusDays(days);

        try {
            Task task = taskService.setTaskDeadline(taskId, deadline);
            System.out.println("\n✅ Prazo definido com sucesso!");
            printTaskDetails(task);
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    /**
     * Exibe estatísticas das tarefas
     */
    private static void showStatistics() {
        System.out.println("📊 === ESTATÍSTICAS DO PROJETO ===\n");

        TaskService.TaskStatistics stats = taskService.getStatistics();
        System.out.println(stats);

        List<Task> overdue = taskService.getOverdueTasks();
        if (!overdue.isEmpty()) {
            System.out.println("\n⚠️  Tarefas atrasadas:");
            overdue.forEach(t -> System.out.println("  - " + t.getTitle()));
        }
    }

    /**
     * Exibe notificações de prazos próximos
     */
    private static void showNotifications() {
        System.out.println("🔔 === NOTIFICAÇÕES ===\n");

        List<Task> nearDeadline = taskService.getTasksNearDeadline();

        if (nearDeadline.isEmpty()) {
            System.out.println("✅ Nenhuma tarefa próxima do prazo.");
        } else {
            System.out.println("⚠️  Tarefas próximas do prazo (menos de 24h):");
            for (Task task : nearDeadline) {
                printTaskDetails(task);
            }
        }

        List<Task> overdue = taskService.getOverdueTasks();
        if (!overdue.isEmpty()) {
            System.out.println("\n🚨 Tarefas ATRASADAS:");
            for (Task task : overdue) {
                printTaskDetails(task);
            }
        }
    }

    /**
     * Imprime detalhes de uma tarefa
     */
    private static void printTaskDetails(Task task) {
        System.out.println("─".repeat(60));
        System.out.println("ID: " + task.getId());
        System.out.println("Título: " + task.getTitle());
        System.out.println("Descrição: " + task.getDescription());
        System.out.println("Prioridade: " + task.getPriority().getDisplayName());
        System.out.println("Status: " + task.getStatus().getDisplayName());
        System.out.println("Responsável: " + (task.getAssignedTo() != null ?
                task.getAssignedTo() : "Não atribuído"));
        if (task.getDeadline() != null) {
            System.out.println("Prazo: " + task.getDeadline());
            if (task.isOverdue()) {
                System.out.println("⚠️  ATRASADA!");
            } else if (task.isNearDeadline()) {
                System.out.println("⏰ PRAZO PRÓXIMO!");
            }
        }
        System.out.println();
    }

    /**
     * Lê uma opção inteira do usuário
     */
    private static int readIntOption() {
        try {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}