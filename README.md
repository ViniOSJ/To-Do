# To-Do

Aplicação de lista de tarefas com Spring Boot, Spring Data JPA, SQLite e interface web em português.

## Requisitos

- Java 21

## Executar

Na raiz do projeto:

```bash
./mvnw spring-boot:run
```

Abra `http://localhost:8080`. Os dados são mantidos no arquivo `todo.db` criado na raiz.

## API

| Método | Caminho | Ação |
| --- | --- | --- |
| `GET` | `/api/tasks` | Lista tarefas pendentes e depois concluídas |
| `POST` | `/api/tasks` | Cria uma tarefa |
| `PUT` | `/api/tasks/{id}` | Atualiza os dados e o estado da tarefa |
| `PATCH` | `/api/tasks/{id}/completed` | Altera o estado de conclusão |
| `DELETE` | `/api/tasks/{id}` | Exclui a tarefa |

Exemplo de criação:

```json
{
  "title": "Preparar apresentação",
  "description": "Revisar os slides",
  "priority": "HIGH",
  "dueDate": "2026-12-30"
}
```

Prioridades aceitas: `LOW`, `MEDIUM` e `HIGH`. A data de vencimento é opcional e usa o formato ISO `AAAA-MM-DD`.
