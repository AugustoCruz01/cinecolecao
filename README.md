# 🎬 CineColeção

**Sistema de organização de coleções de filmes em mídia física**

O CineColeção é uma aplicação desenvolvida como Trabalho Final da disciplina **Desenvolvimento Back-end II**, do curso de Tecnologia em Sistemas para Internet (TSI).

O projeto tem como objetivo auxiliar colecionadores de filmes em mídia física na organização de suas coleções, permitindo cadastrar filmes, registrar seus exemplares físicos e documentar ocorrências relacionadas a esses itens, como danos, perdas e extravios.

---

## 📚 Informações acadêmicas

- **Disciplina:** Desenvolvimento Back-end II
- **Turma:** TSI-4AN
- **Professora:** Maria Eduarda Carvalho
- **Linguagem:** Java 21
- **Framework:** Spring Boot
- **Banco de dados:** PostgreSQL

## 🎯 Objetivo do projeto

O CineColeção foi pensado para atender a uma necessidade de pessoas que colecionam filmes em formatos físicos, como DVD e Blu-ray.

Além de permitir a catalogação dos filmes, o sistema possibilita registrar informações específicas de cada mídia, como edição, estado de conservação, raridade e valor estimado.

Outro diferencial é o registro de ocorrências, permitindo documentar situações como danos, perdas e extravios. Dessa forma, o colecionador pode manter um histórico dos acontecimentos relacionados aos itens de sua coleção.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Desenvolvimento do backend |
| Spring Web MVC | Criação dos endpoints REST |
| Spring Data JPA | Persistência e acesso aos dados |
| Hibernate | Mapeamento objeto-relacional |
| PostgreSQL 18 | Banco de dados relacional |
| Maven | Gerenciamento de dependências |
| Jakarta Validation | Validação dos dados recebidos |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Postman | Testes das requisições HTTP |
| Git e GitHub | Versionamento e hospedagem do código |

## 🏗️ Organização do projeto

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades de cada parte da aplicação.

A estrutura principal está organizada da seguinte maneira:

```text
src/
└── main/
    ├── java/
    │   └── br/com/cinecolecao/
    │       ├── controller/
    │       ├── dto/
    │       ├── entity/
    │       ├── exception/
    │       ├── repository/
    │       ├── service/
    │       └── CineColecaoApplication.java
    │
    └── resources/
        └── application.properties
```

### Responsabilidade de cada camada

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints da API.
- **Service:** concentra as regras de negócio e coordena as operações da aplicação.
- **Repository:** realiza a comunicação com o banco de dados por meio do Spring Data JPA.
- **Entity:** representa as entidades que serão persistidas no banco de dados.
- **DTO:** define os dados recebidos e devolvidos pela API, evitando expor diretamente as entidades.
- **Exception:** contém as exceções personalizadas e o tratamento global de erros.

## 🗃️ Entidades e relacionamentos

O sistema possui três entidades principais.

### 1. Filme

Armazena as informações gerais de cada filme.

Campos:
- `id`
- `titulo`
- `diretor`
- `anoLancamento`
- `genero`
- `duracao`
- `classificacaoIndicativa`
- `sinopse`

### 2. MidiaFisica

Representa cada exemplar físico pertencente à coleção.

Campos:
- `id`
- `formato`
- `edicao`
- `anoAquisicao`
- `estadoConservacao`
- `raridade`
- `valorEstimado`
- `observacoes`
- `filme`

### 3. RegistroOcorrencia

Armazena acontecimentos relacionados a uma mídia física.

Campos:
- `id`
- `tipoOcorrencia`
- `descricao`
- `dataOcorrencia`
- `situacao`
- `midiaFisica`

### Relacionamentos

O sistema possui os seguintes relacionamentos:

- **Filme 1:N MidiaFisica:** um filme pode possuir várias mídias físicas, mas cada mídia pertence a um único filme.
- **MidiaFisica 1:N RegistroOcorrencia:** uma mídia pode possuir vários registros de ocorrência, mas cada ocorrência pertence a uma única mídia.

Os relacionamentos são representados utilizando as anotações JPA `@OneToMany` e `@ManyToOne`.

## ⚙️ Funcionalidades implementadas

### Gerenciamento de filmes

- Cadastrar filmes.
- Listar todos os filmes.
- Consultar filme pelo ID.
- Atualizar informações de um filme.
- Excluir filmes, respeitando as regras de relacionamento.

### Gerenciamento de mídias físicas

- Cadastrar mídias físicas.
- Listar todas as mídias.
- Consultar mídia pelo ID.
- Atualizar informações de uma mídia.
- Excluir mídias, respeitando os registros de ocorrência vinculados.
- Associar cada mídia a um filme existente.

### Gerenciamento de ocorrências

- Cadastrar registros de ocorrência.
- Listar todas as ocorrências.
- Consultar ocorrência pelo ID.
- Atualizar registros de ocorrência.
- Excluir registros de ocorrência.
- Associar cada ocorrência a uma mídia física existente.

### Validações e tratamento de erros

Foram implementadas validações utilizando Jakarta Validation, incluindo:

- Verificação de campos obrigatórios.
- Validação de valores positivos.
- Validação de dados numéricos obrigatórios.
- Verificação da existência de filmes e mídias antes de estabelecer relacionamentos.

Também foram criadas exceções personalizadas para tratar situações como:
- Filme não encontrado.
- Mídia física não encontrada.
- Registro de ocorrência não encontrado.
- Tentativa de exclusão não permitida.

O `GlobalExceptionHandler`, utilizando `@RestControllerAdvice`, centraliza o tratamento dessas exceções e retorna respostas HTTP apropriadas.

Entre os status utilizados estão:
- `200 OK`: consulta realizada com sucesso.
- `201 Created`: cadastro realizado com sucesso.
- `204 No Content`: exclusão realizada com sucesso.
- `400 Bad Request`: dados inválidos.
- `404 Not Found`: recurso não encontrado.
- `409 Conflict`: operação não permitida devido a uma regra de negócio.

## 💾 Banco de dados

O projeto utiliza PostgreSQL como banco de dados relacional.

O Spring Data JPA é responsável pela persistência das informações, enquanto o Hibernate realiza o mapeamento entre as entidades Java e as tabelas do banco.

Atualmente, a configuração utiliza:

```properties
spring.application.name=cinecolecao

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/cinecolecao}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

A propriedade `spring.jpa.hibernate.ddl-auto=update` permite que o Hibernate atualize a estrutura das tabelas conforme as entidades mapeadas.

**Importante:** não são utilizadas senhas reais diretamente no repositório. As credenciais devem ser configuradas por variáveis de ambiente.

## 🚀 Como executar o projeto

### Pré-requisitos

Antes de executar a aplicação, é necessário possuir:

- Java JDK 21 instalado.
- PostgreSQL instalado e em execução.
- Maven instalado, caso a execução seja feita pelo terminal sem o Maven Wrapper.
- IntelliJ IDEA ou outra IDE compatível com projetos Maven.

### 1. Clonar o repositório

Abra um terminal e execute:

```bash
git clone https://github.com/AugustoCruz01/cinecolecao
```

Substitua `https://github.com/AugustoCruz01/cinecolecao` pelo endereço HTTPS do repositório no GitHub.

Entre na pasta do projeto:

```bash
cd cinecolecao
```

### 2. Criar o banco de dados

Abra o PostgreSQL utilizando o pgAdmin ou outro cliente de sua preferência.

Crie um banco de dados com o nome:

```sql
CREATE DATABASE cinecolecao;
```

O banco deve estar acessível localmente na porta padrão `5432`, salvo se a configuração for alterada.

### 3. Configurar as variáveis de ambiente

A aplicação utiliza três variáveis de ambiente:

| Variável | Exemplo |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/cinecolecao` |
| `DB_USERNAME` | `postgres` |
| `DB_PASSWORD` | Sua senha local do PostgreSQL |

No IntelliJ IDEA:

1. Abra o projeto.
2. Acesse **Run > Edit Configurations**.
3. Selecione a configuração da classe principal.
4. Localize o campo **Environment variables**.
5. Configure as três variáveis.
6. Salve as alterações.

Não compartilhe nem envie sua senha para o GitHub.

### 4. Executar a aplicação

No IntelliJ IDEA:

1. Localize `CineColecaoApplication.java`.
2. Abra o arquivo.
3. Clique no botão verde de execução.
4. Aguarde a inicialização do Spring Boot.

A aplicação estará disponível em:

```text
http://localhost:8080
```

Se a inicialização ocorrer corretamente, o console apresentará uma mensagem semelhante a:

```text
Started CineColecaoApplication
```

### 5. Executar pelo terminal (alternativa)

Caso o Maven esteja instalado e configurado:

```bash
mvn spring-boot:run
```

## 🌐 Endpoints da API

A aplicação disponibiliza endpoints REST para as três entidades.

### Filmes

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/filmes` | Cadastrar filme |
| GET | `/filmes` | Listar filmes |
| GET | `/filmes/{id}` | Consultar filme |
| PUT | `/filmes/{id}` | Atualizar filme |
| DELETE | `/filmes/{id}` | Excluir filme |

### Mídias físicas

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/midias` | Cadastrar mídia |
| GET | `/midias` | Listar mídias |
| GET | `/midias/{id}` | Consultar mídia |
| PUT | `/midias/{id}` | Atualizar mídia |
| DELETE | `/midias/{id}` | Excluir mídia |

### Registros de ocorrência

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/ocorrencias` | Cadastrar ocorrência |
| GET | `/ocorrencias` | Listar ocorrências |
| GET | `/ocorrencias/{id}` | Consultar ocorrência |
| PUT | `/ocorrencias/{id}` | Atualizar ocorrência |
| DELETE | `/ocorrencias/{id}` | Excluir ocorrência |

## 🧪 Testes da aplicação

Os testes manuais dos endpoints foram realizados utilizando o Postman.

Foram verificadas operações de cadastro e consulta das três entidades, incluindo os relacionamentos entre elas.

Durante a demonstração:
- Foram consultados filmes previamente cadastrados.
- Foi cadastrada uma mídia física vinculada ao filme Interestelar.
- Foi consultada a listagem de mídias físicas.
- Foi cadastrada uma ocorrência de dano vinculada à mídia física.
- Foi consultada a listagem de ocorrências.

As operações de cadastro retornaram `201 Created`, enquanto as consultas de listagem retornaram `200 OK`.

## 📌 Situação atual e próximos passos

O backend do CineColeção está implementado e integrado ao PostgreSQL, com as três entidades relacionadas, operações CRUD, DTOs, validações e tratamento de exceções.

Para atender integralmente ao enunciado do Trabalho Final, ainda é necessário desenvolver e integrar as seguintes funcionalidades:

- [ ] Criar uma interface web utilizando HTML, CSS e JavaScript ou tecnologia equivalente.
- [ ] Integrar a interface web aos endpoints do backend.
- [ ] Permitir que o usuário realize as principais operações pela interface.
- [ ] Implementar a exportação de dados em JSON ou XML por meio de um arquivo baixável pela interface.
- [ ] Realizar testes integrados da interface, backend e exportação.

**Observação:** a API já recebe e retorna dados em JSON nas requisições HTTP. Entretanto, isso não equivale à funcionalidade de exportação de um arquivo para download exigida pelo trabalho.

## 🔮 Melhorias futuras

Além dos requisitos acadêmicos, algumas melhorias podem ser incorporadas futuramente:

- Pesquisa de filmes por título, diretor ou gênero.
- Filtros por formato, raridade e estado de conservação.
- Histórico de ocorrências por mídia física.
- Melhor acompanhamento do valor estimado da coleção.
- Interface visual mais intuitiva para os colecionadores.

## 👩‍💻 Desenvolvimento

Projeto acadêmico desenvolvido para a disciplina de Desenvolvimento Back-end II, com foco na aplicação prática de Java, Spring Boot, arquitetura em camadas, APIs REST, persistência relacional e operações CRUD.
