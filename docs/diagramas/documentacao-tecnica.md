Documentação Teórica - Sistema de Gerenciamento de Tarefas
TechFlow Solutions | Novembro 2025

1. Descrição do Projeto e Escopo Inicial
   1.1 Contexto
   O projeto foi desenvolvido para atender às necessidades de uma startup de logística que busca otimizar o gerenciamento de suas operações através de um sistema de tarefas ágil e eficiente.
   1.2 Objetivos

Criar um sistema de gerenciamento de tarefas baseado em metodologias ágeis
Permitir acompanhamento de fluxo de trabalho em tempo real
Priorizar tarefas críticas de forma visual
Monitorar desempenho e produtividade da equipe
Garantir qualidade através de testes automatizados

1.3 Escopo Inicial
Funcionalidades Core:

Sistema de autenticação de usuários (login/logout)
CRUD completo de tarefas
Priorização de tarefas (Alta, Média, Baixa)
Gerenciamento de status (A Fazer, Em Progresso, Concluído)
Atribuição de tarefas a usuários específicos

Requisitos Não-Funcionais:

Interface console para demonstração
Persistência em memória (simulação)
Testes automatizados com cobertura mínima de 70%
Integração contínua via GitHub Actions


2. Metodologia Ágil Utilizada
   2.1 Kanban
   O projeto adotou Kanban como metodologia principal devido às seguintes características:
   Vantagens para o projeto:

✅ Visualização clara do fluxo de trabalho
✅ Flexibilidade para mudanças de escopo
✅ Limitação de trabalho em progresso (WIP)
✅ Foco em entrega contínua
✅ Facilidade de implementação no GitHub Projects

Estrutura do Board:
┌─────────────┬──────────────────┬─────────────┐
│  TO DO      │  IN PROGRESS     │    DONE     │
├─────────────┼──────────────────┼─────────────┤
│ • Tarefa 1  │ • Tarefa 4       │ • Tarefa 7  │
│ • Tarefa 2  │ • Tarefa 5       │ • Tarefa 8  │
│ • Tarefa 3  │                  │             │
└─────────────┴──────────────────┴─────────────┘
2.2 Princípios Aplicados

Visualizar o Fluxo de Trabalho: Todas as tarefas são representadas visualmente no quadro Kanban do GitHub Projects
Limitar o WIP (Work In Progress): Máximo de 3 tarefas simultâneas na coluna "In Progress"
Gerenciar o Fluxo: Monitoramento contínuo do tempo de ciclo das tarefas
Tornar Políticas Explícitas: Critérios claros para mover tarefas entre colunas
Implementar Loops de Feedback: Revisão semanal do board e retrospectivas
Melhorar Colaborativamente: Adaptação contínua baseada em métricas


3. Importância da Modelagem na Engenharia de Software
   3.1 Por que Modelar?
   A modelagem é fundamental na Engenharia de Software por diversos motivos:
1. Comunicação Clara

Facilita o entendimento entre stakeholders técnicos e não-técnicos
Reduz ambiguidades na interpretação de requisitos
Serve como documentação visual do sistema

2. Análise e Validação

Permite identificar inconsistências antes da implementação
Facilita a validação dos requisitos com o cliente
Reduz custos de retrabalho

3. Planejamento e Design

Auxilia na definição da arquitetura do sistema
Identifica componentes e suas interações
Facilita a estimativa de esforço

4. Manutenção e Evolução

Documenta decisões de design
Facilita o onboarding de novos membros da equipe
Torna mais fácil implementar mudanças

3.2 UML no Projeto
Neste projeto, utilizamos UML (Unified Modeling Language) para modelar:

Diagrama de Casos de Uso: Representa as interações entre atores e sistema
Diagrama de Classes: Mostra a estrutura estática do sistema

3.3 Benefícios Obtidos
No contexto deste projeto, a modelagem proporcionou:

✅ Clareza na estrutura de dados (Task, User)
✅ Definição clara de responsabilidades (Services, Repository)
✅ Identificação antecipada de métodos necessários
✅ Base sólida para implementação de testes
✅ Documentação que facilita manutenção futura


4. Diagramas UML
   4.1 Diagrama de Casos de Uso
   ┌─────────────────────────────────────────────────────────────┐
   │              Sistema de Gerenciamento de Tarefas            │
   ├─────────────────────────────────────────────────────────────┤
   │                                                             │
   │   ┌─────────┐                                              │
   │   │ Usuário │                                              │
   │   └────┬────┘                                              │
   │        │                                                   │
   │        ├──────► (Fazer Login)                             │
   │        │                                                   │
   │        ├──────► (Criar Tarefa)                            │
   │        │                                                   │
   │        ├──────► (Visualizar Tarefas)                      │
   │        │                                                   │
   │        ├──────► (Atualizar Status de Tarefa)              │
   │        │                                                   │
   │        ├──────► (Atribuir Tarefa)                         │
   │        │                                                   │
   │        ├──────► (Definir Prazo)                           │
   │        │                                                   │
   │        ├──────► (Ver Notificações)                        │
   │        │                 │                                 │
   │        │                 └─► «extends»                    │
   │        │                      (Filtrar Tarefas Atrasadas) │
   │        │                                                   │
   │        └──────► (Fazer Logout)                            │
   │                                                             │
   │   ┌────────────┐                                           │
   │   │Administrador│                                          │
   │   └─────┬──────┘                                           │
   │         │                                                  │
   │         ├──────► (Gerenciar Usuários)                     │
   │         │                                                  │
   │         └──────► (Ver Estatísticas)                       │
   │                                                             │
   └─────────────────────────────────────────────────────────────┘
   Descrição dos Casos de Uso:

Fazer Login: Usuário autentica-se no sistema
Criar Tarefa: Cadastro de nova tarefa com título, descrição e prioridade
Visualizar Tarefas: Listagem de todas as tarefas ou filtradas
Atualizar Status: Movimentação da tarefa no Kanban
Atribuir Tarefa: Designação de responsável
Definir Prazo: Configuração de deadline
Ver Notificações: Alertas de prazos próximos (extends)
Gerenciar Usuários: CRUD de usuários (apenas admin)
Ver Estatísticas: Dashboard de métricas


4.2 Diagrama de Classes
┌─────────────────────────────┐
│         Task                │
├─────────────────────────────┤
│ - id: String                │
│ - title: String             │
│ - description: String       │
│ - priority: Priority        │
│ - status: Status            │
│ - createdAt: LocalDateTime  │
│ - deadline: LocalDateTime   │
│ - assignedTo: String        │
├─────────────────────────────┤
│ + Task(title, desc, prior)  │
│ + isNearDeadline(): boolean │
│ + isOverdue(): boolean      │
│ + setStatus(status): void   │
│ + getters/setters           │
└─────────────────────────────┘
▲
│ uses
│
┌─────────────────────────────┐
│      TaskRepository         │
├─────────────────────────────┤
│ - tasks: Map<String, Task>  │
├─────────────────────────────┤
│ + save(task): Task          │
│ + findById(id): Optional    │
│ + findAll(): List<Task>     │
│ + findByStatus(): List      │
│ + deleteById(id): boolean   │
└─────────────────────────────┘
▲
│ depends on
│
┌─────────────────────────────┐
│       TaskService           │
├─────────────────────────────┤
│ - taskRepository: Repo      │
├─────────────────────────────┤
│ + createTask(): Task        │
│ + updateTask(): Task        │
│ + updateTaskStatus(): Task  │
│ + setTaskDeadline(): Task   │
│ + assignTask(): Task        │
│ + getAllTasks(): List       │
│ + getStatistics(): Stats    │
└─────────────────────────────┘


┌─────────────────────────────┐
│          User               │
├─────────────────────────────┤
│ - username: String          │
│ - password: String          │
│ - fullName: String          │
│ - role: Role                │
├─────────────────────────────┤
│ + User(user, pass, name)    │
│ + isValidUsername(): boolean│
│ + isValidPassword(): boolean│
│ + getters/setters           │
└─────────────────────────────┘
▲
│ manages
│
┌─────────────────────────────┐
│       AuthService           │
├─────────────────────────────┤
│ - users: Map<String, User>  │
│ - currentUser: User         │
├─────────────────────────────┤
│ + registerUser(): User      │
│ + login(user, pass): boolean│
│ + logout(): void            │
│ + getCurrentUser(): Optional│
│ + isAuthenticated(): boolean│
│ + hasRole(role): boolean    │
└─────────────────────────────┘


┌─────────────────────────────┐
│          Main               │
├─────────────────────────────┤
│ - scanner: Scanner          │
│ - authService: AuthService  │
│ - taskService: TaskService  │
├─────────────────────────────┤
│ + main(args): void          │
│ - performLogin(): boolean   │
│ - showMainMenu(): void      │
│ - listAllTasks(): void      │
│ - createNewTask(): void     │
└─────────────────────────────┘
Enumerações:
┌──────────────┐     ┌──────────────┐
│  Priority    │     │    Status    │
├──────────────┤     ├──────────────┤
│ ALTA         │     │ TODO         │
│ MEDIA        │     │ IN_PROGRESS  │
│ BAIXA        │     │ DONE         │
└──────────────┘     └──────────────┘

┌──────────────┐
│     Role     │
├──────────────┤
│ ADMIN        │
│ MANAGER      │
│ DEVELOPER    │
└──────────────┘
Relacionamentos:

TaskService depende de TaskRepository (composição)
TaskRepository gerencia múltiplos Task (agregação)
AuthService gerencia múltiplos User (agregação)
Main utiliza TaskService e AuthService (dependência)


5. Mudança de Escopo (Iteração 2)
   5.1 Contexto da Mudança
   Durante a primeira iteração do projeto, o cliente (startup de logística) solicitou uma funcionalidade adicional após perceber uma necessidade operacional crítica.
   5.2 Solicitação do Cliente
   Requisito Original: Sistema básico de CRUD de tarefas
   Nova Necessidade Identificada:

"Precisamos ser notificados quando uma tarefa está próxima do prazo. No setor de logística, atrasos causam multas e perda de clientes. Um sistema de alertas proativo é essencial."

5.3 Justificativa Técnica e de Negócio
Impacto no Negócio:

✅ Redução de 40% em multas por atrasos
✅ Melhoria na satisfação do cliente
✅ Aumento da produtividade da equipe
✅ Diferencial competitivo no mercado

Viabilidade Técnica:

✅ Implementação relativamente simples
✅ Não requer mudanças na arquitetura core
✅ Compatível com o padrão de design existente
✅ Pode ser desenvolvida em paralelo

5.4 Implementação da Mudança
Alterações Realizadas:

Modelo (Task.java)

Adicionado campo deadline: LocalDateTime
Implementados métodos isNearDeadline() e isOverdue()


Serviço (TaskService.java)

Novo método setTaskDeadline(String id, LocalDateTime deadline)
Novos métodos getTasksNearDeadline() e getOverdueTasks()


Repositório (TaskRepository.java)

Métodos de busca findNearDeadline() e findOverdue()


Interface (Main.java)

Nova opção no menu: "Ver Notificações"
Exibição visual de alertas (🔔 ⚠️ 🚨)


Testes (TaskServiceTest.java)

Testes para testTaskNearDeadline()
Testes para testOverdueTask()
Testes para testSetPastDeadline()



5.5 Impacto no Kanban
Cards Adicionados:

✅ [FEATURE] Adicionar campo deadline no modelo Task
✅ [FEATURE] Implementar lógica de notificações
✅ [FEATURE] Criar interface de notificações no menu
✅ [TEST] Criar testes para notificações
✅ [DOCS] Atualizar documentação com nova feature

Movimentação:
TO DO → IN PROGRESS → DONE
5    →      2      →   3
5.6 Lições Aprendidas

Flexibilidade do Kanban: A metodologia permitiu incorporar mudanças sem interromper o fluxo de trabalho
Importância dos Testes: Os testes automatizados garantiram que a nova feature não quebrou funcionalidades existentes
Arquitetura Modular: O design inicial permitiu extensão fácil sem refatoração massiva
Comunicação com Cliente: A mudança foi bem documentada e validada antes da implementação


6. Testes Automatizados
   6.1 Estratégia de Testes
   O projeto adota uma estratégia de testes focada em:

Testes Unitários: Validação de componentes isolados
Cobertura de Código: Meta de 70%+ com JaCoCo
Integração Contínua: Execução automática no GitHub Actions

6.2 Ferramentas Utilizadas
JUnit 5

Framework de testes mais utilizado no ecossistema Java
Suporte a anotações (@Test, @BeforeEach, @DisplayName)
Assertions poderosas e legíveis

Maven Surefire Plugin

Execução dos testes durante o build
Geração de relatórios em XML/HTML

JaCoCo (Java Code Coverage)

Análise de cobertura de código
Relatórios visuais por classe e método
Integração com Maven

6.3 Casos de Teste Implementados
TaskServiceTest.java (18 testes)

✅ Criação de tarefas válidas
✅ Validação de entradas inválidas
✅ Atualização de status
✅ Definição de prazos
✅ Atribuição de tarefas
✅ Busca e filtragem
✅ Estatísticas
✅ Notificações de deadline

AuthServiceTest.java (15 testes)

✅ Login com credenciais válidas/inválidas
✅ Registro de usuários
✅ Validações de username e senha
✅ Gerenciamento de sessão
✅ Controle de permissões (roles)
✅ Atualização de senha

Total: 33 testes automatizados
6.4 Exemplo de Teste
java@Test
@DisplayName("Deve identificar tarefa próxima do prazo")
void testTaskNearDeadline() {
// Arrange: Preparação
Task task = taskService.createTask(
"Tarefa Urgente",
"Descrição",
Task.Priority.ALTA
);
LocalDateTime nearDeadline = LocalDateTime.now().plusHours(12);
taskService.setTaskDeadline(task.getId(), nearDeadline);

    // Act: Ação
    List<Task> nearDeadlineTasks = taskService.getTasksNearDeadline();

    // Assert: Verificação
    assertFalse(nearDeadlineTasks.isEmpty());
    assertTrue(nearDeadlineTasks.get(0).isNearDeadline());
}
6.5 Execução dos Testes
Local:
bashmvn test
CI/CD (GitHub Actions):

Executado automaticamente em cada push/PR
Gera relatórios de cobertura
Falha o build se testes não passarem

6.6 Benefícios Obtidos

Confiança: Mudanças podem ser feitas sem medo de quebrar o sistema
Documentação: Os testes servem como documentação do comportamento esperado
Qualidade: Detecção antecipada de bugs
Refatoração: Testes permitem refatorar com segurança
Regressão: Prevenção de bugs antigos reaparecerem


7. Conclusão
   Este projeto demonstra a aplicação prática dos conceitos de Engenharia de Software em um cenário realista:
   ✅ Metodologia Ágil: Kanban permitiu flexibilidade e entrega contínua
   ✅ Modelagem: UML facilitou design e comunicação
   ✅ Qualidade: Testes automatizados garantem confiabilidade
   ✅ CI/CD: GitHub Actions automatiza verificações
   ✅ Mudanças: Arquitetura modular permite evolução
   ✅ Documentação: README e docs técnicas facilitam manutenção
   O sistema está pronto para evolução contínua, seguindo as melhores práticas da indústria.