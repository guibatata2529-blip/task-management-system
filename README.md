# Sistema de Gerenciamento de Tarefas - TechFlow Solutions

## 📋 Descrição do Projeto

Sistema de gerenciamento de tarefas desenvolvido para uma startup de logística, permitindo acompanhamento de fluxo de trabalho em tempo real, priorização de tarefas críticas e monitoramento de desempenho da equipe.

## 🎯 Objetivo

Criar uma solução ágil e eficiente para gestão de tarefas, aplicando princípios de Engenharia de Software e metodologias ágeis (Kanban/Scrum).

## 🏗️ Escopo Inicial

- Sistema de autenticação de usuários (login/logout)
- CRUD completo de tarefas
- Priorização de tarefas (Alta, Média, Baixa)
- Status de tarefas (A Fazer, Em Progresso, Concluído)
- Interface console para demonstração

## 📊 Metodologia Ágil Utilizada

**Kanban** - Escolhido pela natureza contínua do fluxo de trabalho e visualização clara das tarefas em andamento.

### Princípios Aplicados:
- Visualização do fluxo de trabalho
- Limitação de trabalho em progresso (WIP)
- Gerenciamento do fluxo
- Melhoria contínua

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Java 11+
- **Build**: Maven
- **Testes**: JUnit 5
- **CI/CD**: GitHub Actions
- **Controle de Versão**: Git/GitHub

## 📁 Estrutura do Projeto

```
task-management-system/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── techflow/
│   │               ├── model/
│   │               │   ├── Task.java
│   │               │   └── User.java
│   │               ├── service/
│   │               │   ├── TaskService.java
│   │               │   └── AuthService.java
│   │               ├── repository/
│   │               │   └── TaskRepository.java
│   │               └── Main.java
│   └── test/
│       └── java/
│           └── com/
│               └── techflow/
│                   ├── TaskServiceTest.java
│                   └── AuthServiceTest.java
├── docs/
│   ├── diagramas/
│   └── documentacao-tecnica.md
├── .github/
│   └── workflows/
│       └── ci.yml
├── pom.xml
└── README.md
```

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 11 ou superior
- Maven 3.6+

### Passos

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/task-management-system.git
cd task-management-system
```

2. Compile o projeto:
```bash
mvn clean compile
```

3. Execute os testes:
```bash
mvn test
```

4. Execute a aplicação:
```bash
mvn exec:java -Dexec.mainClass="com.techflow.Main"
```

## 🧪 Testes Automatizados

O projeto utiliza **JUnit 5** para testes unitários, cobrindo:
- Validação de criação de tarefas
- Autenticação de usuários
- Atualização de status de tarefas
- Validação de prioridades

Execute os testes com: `mvn test`

## 🔄 Mudança de Escopo (Iteração 2)

### Justificativa
Durante o desenvolvimento, o cliente solicitou a adição de **notificações de prazo** para tarefas com deadline próximo. Esta funcionalidade é crítica para evitar atrasos na logística.

### Alterações Implementadas
- Adição do campo `deadline` no modelo Task
- Implementação de serviço de notificações
- Novos testes para validação de prazos

### Impacto no Kanban
- 3 novos cards adicionados na coluna "To Do"
- 2 cards movidos para "In Progress"
- Feature implementada e movida para "Done"

## 📈 GitHub Actions - CI/CD

Pipeline configurado para:
- ✅ Compilação automática do código
- ✅ Execução de testes unitários
- ✅ Verificação de cobertura de código
- ✅ Validação de estilo de código

O workflow é executado a cada push e pull request na branch `main`.

## 👥 Contribuidores

- **Desenvolvedor Principal**: [Seu Nome]
- **Gestor de Projeto**: [Seu Nome]

## 📝 Licença

Este projeto é desenvolvido para fins acadêmicos - TechFlow Solutions.

## 📞 Contato

Para dúvidas ou sugestões, abra uma issue no repositório.