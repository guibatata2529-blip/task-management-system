package com.techflow.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Classe que representa uma tarefa no sistema de gerenciamento.
 * Contém informações sobre título, descrição, prioridade, status e prazo.
 */
public class Task {

    private String id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime deadline;
    private String assignedTo;

    /**
     * Enumeração para prioridades de tarefas
     */
    public enum Priority {
        ALTA("Alta"),
        MEDIA("Média"),
        BAIXA("Baixa");

        private final String displayName;

        Priority(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    /**
     * Enumeração para status das tarefas (baseado no Kanban)
     */
    public enum Status {
        TODO("A Fazer"),
        IN_PROGRESS("Em Progresso"),
        DONE("Concluído");

        private final String displayName;

        Status(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    /**
     * Construtor padrão que gera ID único e define data de criação
     */
    public Task(String title, String description, Priority priority) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Construtor completo para testes
     */
    public Task(String id, String title, String description, Priority priority,
                Status status, LocalDateTime deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.createdAt = LocalDateTime.now();
        this.deadline = deadline;
    }

    // Getters e Setters

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    /**
     * Verifica se a tarefa está próxima do prazo (menos de 24 horas)
     */
    public boolean isNearDeadline() {
        if (deadline == null) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(deadline.minusHours(24)) && now.isBefore(deadline);
    }

    /**
     * Verifica se a tarefa está atrasada
     */
    public boolean isOverdue() {
        if (deadline == null) {
            return false;
        }
        return LocalDateTime.now().isAfter(deadline) && status != Status.DONE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Task[id=%s, title='%s', priority=%s, status=%s, assignedTo=%s]",
                id, title, priority.getDisplayName(), status.getDisplayName(),
                assignedTo != null ? assignedTo : "Não atribuído");
    }
}