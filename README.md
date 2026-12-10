# MedPro

API REST de médicos, pacientes e consultas. Java 25, Spring Boot, Flyway e autenticação JWT.

## Executar com Docker Compose

Crie um arquivo `.env` na raiz com valores locais para `DB_PASSWORD` e `JWT_SECRET`. O Compose cria o PostgreSQL e aplica as migrations na primeira inicialização.

```powershell
docker compose up --build -d
docker compose ps
docker compose logs -f api
```

A API local fica em `http://localhost:8080`. A migration V7 do PostgreSQL cria o usuário `avaliacao@medpro.local`. A senha de avaliação deve ser compartilhada separadamente. Mantenha o arquivo `.env` fora do repositório.

Para usar o MySQL local já existente, inicie pelo Maven com `SPRING_DATASOURCE_PASSWORD` configurada no ambiente. O perfil Spring `postgres` é ativado pelo Docker. Para executar com PostgreSQL pelo Maven, use também `-Ppostgres` para incluir o driver e o módulo Flyway, defina `SPRING_PROFILES_ACTIVE=postgres` e informe as variáveis do banco.

## Consultas

Envie as credenciais em JSON para `POST /login` com os campos `login` e `senha`. Use o valor retornado em `Authorization: Bearer <token>` para as demais rotas.

| Método e caminho | Corpo ou parâmetros | Sucesso |
|---|---|---|
| `POST /consultas` | `idPaciente`, `idMedico` opcional e `data` em ISO local | `201` com `Location` |
| `GET /consultas` | `page`, `size` e `sort` opcionais | `200` com a página |
| `GET /consultas/{id}` | ID da consulta | `200` com os dados |
| `DELETE /consultas` | `idConsulta` e `motivo` | `204` |

Os motivos aceitos são `PACIENTE_DESISTIU`, `MEDICO_CANCELOU` e `OUTROS`. A listagem é ordenada por data crescente por padrão e mantém as consultas canceladas com o campo `motivoCancelamento`.

## Publicar no Render

1. Envie o repositório ao GitHub e conceda acesso ao professor.
2. Crie um PostgreSQL e um Web Service com runtime Docker na mesma região. Vincule o Web Service à branch `main`.
3. Configure `DB_URL` como `jdbc:postgresql://<host-interno>:5432/<banco>`, além de `DB_USER`, `DB_PASSWORD` e `JWT_SECRET`. Use uma chave de assinatura aleatória exclusiva para a publicação.
4. Confira o status **Live** e teste `POST /login` e `GET /consultas` na URL pública.
5. Entregue o link do GitHub, a URL base do Render e as credenciais de avaliação. Mantenha o serviço disponível até o encerramento da avaliação.
