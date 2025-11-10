package com.techflow.repository;

import com.techflow.model.Task;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Repositório para gerenciamento de tarefas em memória.
 * Simula operações de banco de dados usando coleções Java.
 */
public class TaskRepository {

    private final Map<String, Task> tasks;

    public TaskRepository() {
        this.tasks = new HashMap<>();
    }

    /**
     * Salva ou atualiza uma tarefa
     */
    public Task save(Task task) {
        if (task == null || task.getId() == null) {
            throw new IllegalArgumentException("Task ou ID não pode ser nulo");
        }
        tasks.put(task.getId(), task);
        return task;
    }

    /**
     * Busca uma tarefa por ID
     */
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(tasks.get(id));
    }

    /**
     * Lista todas as tarefas
     */
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    /**
     * Busca tarefas por status
     */
    public List<Task> findByStatus(Task.Status status) {
        return tasks.values().stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toList());
    }

    /**
     * Busca tarefas por prioridade
     */
    public List<Task> findByPriority(Task.Priority priority) {
        return tasks.values().stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }

    /**
     * Busca tarefas atribuídas a um usuário
     */
    public List<Task> findByAssignedTo(String username) {
        return tasks.values().stream()
                .filter(task -> username.equals(task.getAssignedTo()))
                .collect(Collectors.toList());
    }

    /**
     * Busca tarefas próximas do prazo
     */
    public List<Task> findNearDeadline() {
        return tasks.values().stream()
                .filter(Task::isNearDeadline)
                .collect(Collectors.toList());
    }

    /**
     * Busca tarefas atrasadas
     */
    public List<Task> findOverdue() {
        return tasks.values().stream()
                .filter(Task::isOverdue)
                .collect(Collectors.toList());
    }

    /**
     * Remove uma tarefa por ID
     */
    public boolean deleteById(String id) {
        return tasks.remove(id) != null;
    }

    /**
     * Remove todas as tarefas
     */
    public void deleteAll() {
        tasks.clear();
    }

    /**
     * Conta o total de tarefas
     */
    public long count() {
        return tasks.size();
    }

    /**
     * Verifica se existe uma tarefa com o ID especificado
     */
    public boolean existsById(String id) {
        return tasks.containsKey(id);
    }
}