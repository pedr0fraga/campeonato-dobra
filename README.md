# Campeonato de Dobra

Cliente REST desenvolvido em **Java 21** e **Spring Boot** para o exercício **Campeonato de Dobra**.

A aplicação monta o trio de lutadores, envia as fichas para a arena oficial e permite consultar ou ajustar o elenco. Os mentores são responsáveis por iniciar as batalhas na arena.

---

## Como executar

### IntelliJ IDEA

1. Abra o arquivo `pom.xml`.
2. Selecione o **JDK 21**.
3. Execute a classe `CampeonatoDobraApplication`.

### Maven

```bash
mvn spring-boot:run
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

### Arena externa

Por padrão, o cliente utiliza o endereço da arena informado no PDF.

Para apontar a aplicação para outro ambiente, configure a variável de ambiente `ARENA_URL`:

```bash
ARENA_URL=http://localhost:8081
```

> Todas as requisições de escrita feitas na API local são encaminhadas para a arena configurada.

---

## Testando no Swagger

1. Com a aplicação em execução, acesse o Swagger UI.
2. Expanda `GET /api/equipes`.
3. Clique em **Try it out** e depois em **Execute**.
4. Confira o código HTTP e a lista retornada.

### Cadastrar o trio predefinido

1. Expanda `POST /api/equipes/modelo`.
2. Clique em **Try it out**.
3. Informe o header `X-Team-Key` com uma chave única de **4 a 40 caracteres**.
4. Clique em **Execute**.

Essa rota não possui corpo JSON.

Se a arena retornar `201`, copie o ID da equipe e consulte:

```text
GET /api/equipes/{id}/lutadores
```

> Por padrão, os comandos de escrita alteram os dados da arena oficial. Para testes isolados, configure `ARENA_URL` com uma arena de testes ou servidor simulado.

---

## Lutadores do modelo

| Lutador | Elemento | Força | Velocidade | Stamina | Inteligência | Domínio técnico | Round 1 | Round 2 | Round 3 |
|:--|:--:|--:|--:|--:|--:|--:|:--|:--|:--|
| **Ignis** | FOGO | 100 | 85 | 70 | 60 | 50 | FORCA | VELOCIDADE | STAMINA |
| **Nami** | AGUA | 50 | 60 | 85 | 100 | 70 | INTELIGENCIA | STAMINA | DOMINIO_TECNICA |
| **Atlas** | TERRA | 85 | 50 | 100 | 60 | 70 | STAMINA | FORCA | DOMINIO_TECNICA |

Cada ficha utiliza os valores **50, 60, 70, 85 e 100** uma única vez, totalizando **365 pontos**.

A primeira habilidade em `ordemCombate` é usada no primeiro round, a segunda no segundo round e a terceira no terceiro round.

---

## Rotas locais

| Método | Rota | Operação |
|:--|:--|:--|
| `POST` | `/api/equipes/modelo` | Cadastrar o trio predefinido |
| `POST` | `/api/equipes` | Cadastrar uma equipe com JSON |
| `GET` | `/api/equipes` | Listar todas as equipes |
| `GET` | `/api/equipes/{id}` | Consultar uma equipe |
| `GET` | `/api/equipes/{id}/lutadores` | Listar os lutadores da equipe |
| `GET` | `/api/lutadores/{id}` | Consultar um lutador |
| `PUT` | `/api/lutadores/{id}` | Substituir toda a ficha do lutador |
| `PUT` | `/api/lutadores/{id}/ordem-combate` | Atualizar a ordem de combate |
| `DELETE` | `/api/lutadores/{id}` | Remover lutador |
| `POST` | `/api/equipes/{id}/lutadores` | Repor um lutador na equipe |
| `DELETE` | `/api/equipes/{id}` | Remover equipe |

### Atualizando a ordem de combate

Envie uma lista JSON no corpo da requisição:

```json
["FORCA", "VELOCIDADE", "STAMINA"]
```

### Regras gerais

- Todas as rotas de escrita exigem o header `X-Team-Key`.
- Requisições com corpo devem utilizar `Content-Type: application/json`.
- O repositório adiciona o header do túnel ao encaminhar as chamadas.
- A arena protege a ordem de combate nas consultas.
- A arena valida as regras de cadastro e alteração.
- O cliente retorna o **status HTTP** e o **corpo** fornecidos pela arena, inclusive erros de negócio.

---

## Estrutura do projeto

| Pacote | Responsabilidade |
|:--|:--|
| `controller` | Define as rotas e trata erros locais |
| `service` | Monta o trio em `EquipeService.cadastrarModelo` e define as operações |
| `repository` | Acessa a API oficial usando `RestClient`; a arena armazena as fichas |
| `model` | Contém os contratos `Equipe` e `Lutador` |
| `utils` | Contém os enums `Elemento`, `Habilidade` e `ValorStat` |

### Exemplo de conversão de stat

O enum `ValorStat.CEM` é enviado no JSON como o número `100`.
