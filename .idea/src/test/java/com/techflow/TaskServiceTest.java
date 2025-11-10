package com.techflow;

import com.techflow.model.Task;
import com.techflow.repository.TaskRepository;
import com.techflow.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o TaskService
 * Cobre criação, atualização, busca e validações de tarefas
 */
@DisplayName("Testes do Serviço de Tarefas")
class TaskServiceTest {

    private TaskService taskService;
    private TaskRepository taskRepository;

    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
        taskService = new TaskService(taskRepository);
    }

    @Test
    @DisplayName("Deve criar uma tarefa com sucesso")
    void testCreateTask() {
        // Arrange
        String title = "Implementar login";
        String description = "Criar tela de login do sistema";
        Task.Priority priority = Task.Priority.ALTA;

        // Act
        Task task = taskService.createTask(title, description, priority);

        // Assert
        assertNotNull(task);
        assertNotNull(task.getId());
        assertEquals(title, task.getTitle());
        assertEquals(description, task.getDescription());
        assertEquals(priority, task.getPriority());
        assertEquals(Task.Status.TODO, task.getStatus());
        assertNotNull(task.getCreatedAt());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar tarefa sem título")
    void testCreateTaskWithoutTitle() {
        // Arrange
        String title = "";
        String description = "Descrição válida";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask(title, description, Task.Priority.MEDIA);
        });
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar tarefa com título muito longo")
    void testCreateTaskWithLongTitle() {
        // Arrange
        String title = "a".repeat(101); // 101 caracteres
        String description = "Descrição válida";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask(title, description, Task.Priority.MEDIA);
        });
    }

    @Test
    @DisplayName("Deve atualizar o status de uma tarefa")
    void testUpdateTaskStatus() {
        // Arrange
        Task task = taskService.createTask("Tarefa Teste", "Descrição", Task.Priority.MEDIA);
        String taskId = task.getId();

        // Act
        Task updatedTask = taskService.updateTaskStatus(taskId, Task.Status.IN_PROGRESS);

        // Assert
        assertEquals(Task.Status.IN_PROGRESS, updatedTask.getStatus());
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar tarefa inexistente")
    void testUpdateNonExistentTask() {
        // Arrange
        String nonExistentId = "id-inexistente";

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTaskStatus(nonExistentId, Task.Status.DONE);
        });
    }

    @Test
    @DisplayName("Deve definir prazo para uma tarefa")
    void testSetTaskDeadline() {
        // Arrange
        Task task = taskService.createTask("Tarefa com Prazo", "Descrição", Task.Priority.ALTA);
        LocalDateTime deadline = LocalDateTime.now().plusDays(3);

        // Act
        Task updatedTask = taskService.setTaskDeadline(task.getId(), deadline);

        // Assert
        assertNotNull(updatedTask.getDeadline());
        assertEquals(deadline, updatedTask.getDeadline());
    }

    @Test
    @DisplayName("Deve lançar exceção ao definir prazo no passado")
    void testSetPastDeadline() {
        // Arrange
        Task task = taskService.createTask("Tarefa Teste", "Descrição", Task.Priority.MEDIA);
        LocalDateTime pastDeadline = LocalDateTime.now().minusDays(1);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.setTaskDeadline(task.getId(), pastDeadline);
        });
    }

    @Test
    @DisplayName("Deve atribuir tarefa a um usuário")
    void testAssignTask() {
        // Arrange
        Task task = taskService.createTask("Tarefa para Atribuir", "Descrição", Task.Priority.MEDIA);
        String username = "joao.silva";

        // Act
        Task assignedTask = taskService.assignTask(task.getId(), username);

        // Assert
        assertEquals(username, assignedTask.getAssignedTo());
    }

    @Test
    @DisplayName("Deve buscar tarefa por ID")
    void testGetTaskById() {
        // Arrange
        Task task = taskService.createTask("Tarefa Busca", "Descrição", Task.Priority.BAIXA);

        // Act
        Optional<Task> foundTask = taskService.getTaskById(task.getId());

        // Assert
        assertTrue(foundTask.isPresent());
        assertEquals(task.getId(), foundTask.get().getId());
    }

    @Test
    @DisplayName("Deve listar todas as tarefas")
    void testGetAllTasks() {
        // Arrange
        taskService.createTask("Tarefa 1", "Descrição 1", Task.Priority.ALTA);
        taskService.createTask("Tarefa 2", "Descrição 2", Task.Priority.MEDIA);
        taskService.createTask("Tarefa 3", "Descrição 3", Task.Priority.BAIXA);

        // Act
        List<Task> tasks = taskService.getAllTasks();

        // Assert
        assertEquals(3, tasks.size());
    }

    @Test
    @DisplayName("Deve filtrar tarefas por status")
    void testGetTasksByStatus() {
        // Arrange
        Task task1 = taskService.createTask("Tarefa 1", "Descrição", Task.Priority.ALTA);
        Task task2 = taskService.createTask("Tarefa 2", "Descrição", Task.Priority.MEDIA);
        taskService.updateTaskStatus(task1.getId(), Task.Status.IN_PROGRESS);

        // Act
        List<Task> todoTasks = taskService.getTasksByStatus(Task.Status.TODO);
        List<Task> inProgressTasks = taskService.getTasksByStatus(Task.Status.IN_PROGRESS);

        // Assert
        assertEquals(1, todoTasks.size());
        assertEquals(1, inProgressTasks.size());
    }

    @Test
    @DisplayName("Deve retornar tarefas de alta prioridade")
    void testGetHighPriorityTasks() {
        // Arrange
        taskService.createTask("Tarefa Alta", "Descrição", Task.Priority.ALTA);
        taskService.createTask("Tarefa Média", "Descrição", Task.Priority.MEDIA);
        taskService.createTask("Tarefa Alta 2", "Descrição", Task.Priority.ALTA);

        // Act
        List<Task> highPriorityTasks = taskService.getHighPriorityTasks();

        // Assert
        assertEquals(2, highPriorityTasks.size());
    }

    @Test
    @DisplayName("Deve retornar tarefas de um usuário específico")
    void testGetUserTasks() {
        // Arrange
        Task task1 = taskService.createTask("Tarefa 1", "Descrição", Task.Priority.ALTA);
        Task task2 = taskService.createTask("Tarefa 2", "Descrição", Task.Priority.MEDIA);
        Task task3 = taskService.createTask("Tarefa 3", "Descrição", Task.Priority.BAIXA);

        taskService.assignTask(task1.getId(), "joao");
        taskService.assignTask(task2.getId(), "maria");
        taskService.assignTask(task3.getId(), "joao");

        // Act
        List<Task> joaoTasks = taskService.getUserTasks("joao");

        // Assert
        assertEquals(2, joaoTasks.size());
    }

    @Test
    @DisplayName("Deve deletar uma tarefa")
    void testDeleteTask() {
        // Arrange
        Task task = taskService.createTask("Tarefa para Deletar", "Descrição", Task.Priority.MEDIA);
        String taskId = task.getId();

        // Act
        boolean deleted = taskService.deleteTask(taskId);

        // Assert
        assertTrue(deleted);
        assertFalse(taskService.getTaskById(taskId).isPresent());
    }

    @Test
    @DisplayName("Deve retornar estatísticas corretas")
    void testGetStatistics() {
        // Arrange
        Task task1 = taskService.createTask("Tarefa 1", "Descrição", Task.Priority.ALTA);
        Task task2 = taskService.createTask("Tarefa 2", "Descrição", Task.Priority.MEDIA);
        Task task3 = taskService.createTask("Tarefa 3", "Descrição", Task.Priority.BAIXA);

        taskService.updateTaskStatus(task1.getId(), Task.Status.IN_PROGRESS);
        taskService.updateTaskStatus(task2.getId(), Task.Status.DONE);

        // Act
        TaskService.TaskStatistics stats = taskService.getStatistics();

        // Assert
        assertEquals(1, stats.todoCount);
        assertEquals(1, stats.inProgressCount);
        assertEquals(1, stats.doneCount);
    }

    @Test
    @DisplayName("Deve identificar tarefa próxima do prazo")
    void testTaskNearDeadline() {
        // Arrange
        Task task = taskService.createTask("Tarefa Urgente", "Descrição", Task.Priority.ALTA);
        LocalDateTime nearDeadline = LocalDateTime.now().plusHours(12);
        taskService.setTaskDeadline(task.getId(), nearDeadline);

        // Act
        List<Task> nearDeadlineTasks = taskService.getTasksNearDeadline();

        // Assert
        assertFalse(nearDeadlineTasks.isEmpty());
        assertTrue(nearDeadlineTasks.get(0).isNearDeadline());
    }

    @Test
    @DisplayName("Deve identificar tarefa atrasada")
    void testOverdueTask() {
        // Arrange
        Task task = new Task(
                "task-id",
                "Tarefa Atrasada",
                "Descrição",
                Task.Priority.ALTA,
                Task.Status.TODO,
                LocalDateTime.now().minusDays(1) // Prazo ontem
        );
        taskRepository.save(task);

        // Act
        List<Task> overdueTasks = taskService.getOverdueTasks();

        // Assert
        assertFalse(overdueTasks.isEmpty());
        assertTrue(overdueTasks.get(0).isOverdue());
    }
}