# Tasuku - Arquitetura em Camadas

API para criar, obter, atualizar e deletar tarefas, implementada com **arquitetura em camadas (Layered
Architecture)**.

O objetivo do projeto não é a aplicação em si, mas o estudo de arquiteturas de software.

## Funcionalidades

- Criar tarefa
- Listar e obter tarefas
- Atualizar tarefa
- Deletar tarefa

## Endpoints

| Método   | Rota          | Descrição           |
|----------|---------------|---------------------|
| `POST`   | `/tasks`      | Cria uma tarefa     |
| `GET`    | `/tasks`      | Lista as tarefas    |
| `GET`    | `/tasks/{id}` | Obtém uma tarefa    |
| `PUT`    | `/tasks/{id}` | Atualiza uma tarefa |
| `DELETE` | `/tasks/{id}` | Deleta uma tarefa   |

## Arquitetura

```
Controller  ->  Service  -> Panache ->  Database
```

- **Controller:** recebe as requisições HTTP, valida a entrada e devolve as respostas.
- **Service:** contém as regras de negócio.
- **Panache:** representa a tarefa e acessa os dados diretamente, usando o padrão Active Record do Panache, sem
  uma camada de repositório separada.

Cada camada depende apenas da camada imediatamente abaixo.

## Requisitos

- Java
- Maven
- Quarkus CLI

## Como executar

```bash
git clone https://github.com/hzokbe/tasuku-layered-architecture

cd tasuku-layered-architecture

quarkus dev
```

## Licença

Este projeto está licenciado sob a licença MIT. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.
