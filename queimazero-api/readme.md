# QueimaZero API (AntiQueimada-java)
![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

API REST para monitoramento de queimadas e envio de alertas automáticos para agricultores. Este projeto foi desenvolvido como solução para a **Global Solution 2025** da FIAP, focada no tema de **Eventos Extremos**.

## Índice

- [Descrição](#descrição)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Estrutura de Pastas](#estrutura-de-pastas)
- [Configuração](#configuração)
- [Uso](#uso)
- [Contribuindo](#contribuindo)
- [Licença](#licença)

---

## Descrição

Em resposta ao desafio da FIAP de criar soluções tecnológicas para **eventos extremos da natureza**, o **QueimaZero** é uma API REST desenvolvida em Java e Spring Boot. A sua principal missão é atuar como um **sistema de alerta antecipado**, monitorando focos de queimadas em tempo real e enviando notificações automáticas para pequenos agricultores que estejam próximos a uma área de risco.

Este back-end é o coração de um ecossistema maior, projetado para se integrar com:
* Um serviço em **Python** que coleta dados de fontes oficiais (INPE).
* Um **Chatbot** (IBM Watson) para interação e suporte ao usuário via canais digitais como o Telegram.

O sistema armazena informações sobre agricultores, realiza cálculos de proximidade otimizados (usando o algoritmo de Haversine) e automatiza o envio de alertas para mitigar os impactos de incêndios florestais.

## Funcionalidades

- **Cadastro de Agricultores:** Permite o registro de agricultores, incluindo nome, telefone e endereço.
- **Geocodificação Automática:** Converte automaticamente o endereço de texto do agricultor (ex: "Rua X, 123") em coordenadas geográficas (latitude e longitude) ao salvar.
- **Registro de Pontos de Queimada:** API para receber e armazenar focos de queimada com geolocalização e intensidade.
- **Gerenciamento de Municípios:** Permite o cadastro de municípios e os cria automaticamente caso não existam ao registrar um agricultor.
- **Filtro Geográfico Otimizado:** Utiliza uma abordagem de duas etapas (caixa delimitadora + raio de Haversine) para encontrar eficientemente os agricultores em risco.
- **Envio de Alertas Automáticos:** Notifica os agricultores via Telegram quando um foco de queimada é detectado em um raio de proximidade pré-definido.
- **API RESTful:** Expõe endpoints para integração com outras aplicações.

## Tecnologias

- **Java 17**
- **Spring Boot 3.x**
- **Spring Data JPA / Hibernate**
- **Maven** ou **Gradle** (Gerenciador de Dependências)
- **Banco de Dados:** MySQL (ou outro banco relacional compatível com JPA)
- **Telegram Bot API** para o serviço de notificações.

## Estrutura de Pastas

```
src/
└── main/
    ├── java/
    │   └── com/queimazero/queimazeroAPI/
    │       ├── controllers/      # Controllers REST
    │       ├── dto/              # Objetos de Transferência de Dados (DTOs)
    │       ├── entities/         # Entidades JPA (@Entity)
    │       ├── repositories/     # Interfaces JPA Repository
    │       └── services/         # Lógica de negócio
    └── resources/
          └── application.properties    # Configuração da aplicação
```

## Configuração

### Pré-requisitos
- Java 17+ (JDK)
- Maven 3.x+ ou Gradle 7.x+
- MySQL Server (ou outro de sua preferência)
- Um bot do Telegram com seu respectivo token de acesso.

### Passos

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/SEU_USUARIO/AntiQueimada-java.git](https://github.com/SEU_USUARIO/AntiQueimada-java.git)
    cd AntiQueimada-java
    ```

2.  **Banco de Dados:**
    Crie um banco de dados em seu servidor MySQL chamado `QueimaZero`.
    No arquivo `src/main/resources/application.properties`, configure as variáveis de acesso ao banco:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/QueimaZero
    spring.datasource.username=SEU_USUARIO
    spring.datasource.password=SUA_SENHA

    # (Opcional, para desenvolvimento) Cria/atualiza as tabelas automaticamente.
    # Use 'validate' ou remova a linha em produção.
    spring.jpa.hibernate.ddl-auto=update
    ```

3.  **Telegram Bot:**
    Configure o token do seu bot no arquivo `application.properties`:
    ```properties
    telegram.bot.token=SEU_TOKEN_AQUI
    ```

4.  **Execução:**
    Compile e execute a aplicação com Maven ou Gradle:
    ```bash
    # Usando Maven
    ./mvnw spring-boot:run

    # Ou usando Gradle
    ./gradlew bootRun
    ```
    A API estará rodando em `http://localhost:8080`.

## Uso

A API pode ser explorada através da interface do Swagger UI, que estará disponível em `http://localhost:8080/swagger-ui.html` após a execução do projeto (requer a dependência `springdoc-openapi-starter-webmvc-ui`).

Alternativamente, você pode usar `curl` ou outra ferramenta de API para interagir com os endpoints.

### Endpoints Principais

| Método | URL | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/ponto-queimadas` | Registra um novo foco de queimada. |
| `POST` | `/api/ponto-queimadas/batch` | Registra múltiplos focos de queimada. |
| `GET` | `/api/ponto-queimadas/{id}` | Consulta um foco de queimada pelo ID. |
| `POST` | `/api/agricultores` | Cadastra um novo agricultor. |
| `POST` | `/api/agricultores/batch` | Cadastra múltiplos agricultores. |
| `GET` | `/api/agricultores/{id}` | Consulta um agricultor pelo ID. |
| `POST` | `/api/municipios` | Cadastra um novo município. |
| `POST` | `/api/municipios/batch` | Cadastra múltiplos municípios. |
| `GET` | `/api/municipios/{id}` | Consulta um município pelo ID. |

### Exemplos de Requisição

#### 1. Cadastrar um Município
```bash
POST http://localhost:8080/api/municipios \
"Content-Type: application/json" \
{
    "nomeMunicipio": "Atibaia",
    "ufMunicipio": "SP"
}
```

#### 2. Cadastrar um Agricultor
O endereço será convertido em coordenadas e o município será criado automaticamente se não existir.
```bash
POST http://localhost:8080/api/agricultores \
"Content-Type: application/json" \
{
    "nomeAgricultor": "João da Silva",
    "telefoneAgricultor": "(11) 98123-4567",
    "enderecoAgricultor": "Estrada do Jequitibá, 100",
    "municipio": "Atibaia"
}
```

#### 3. Registrar um Ponto de Queimada
Este é o gatilho que inicia a verificação e o envio de alertas.
```bash
POST http://localhost:8080/api/ponto-queimadas 
"Content-Type: application/json" \
{
  "dataQueimada": "2025-08-07T14:30:00",
  "intensidadeQueimada": "Alta",
  "municipio": "Atibaia",
  "latitudeQueimada": -23.1310,
  "longitudeQueimada": -46.5550
}
```

## Contribuindo

Pull requests são bem-vindos! Para mudanças maiores, por favor, abra uma issue primeiro para discutir o que você gostaria de mudar.

1.  Fork este repositório.
2.  Crie sua branch de feature (`git checkout -b feature/AmazingFeature`).
3.  Commit suas alterações (`git commit -m 'feat: Add some AmazingFeature'`).
4.  Push para a branch (`git push origin feature/AmazingFeature`).
5.  Abra um Pull Request.

## Demonstrações em Vídeo

Para uma visão geral e técnica do projeto, confira os vídeos abaixo:

1.  **Demonstração Completa (End-to-End):** Um resumo visual de 1 minuto mostrando o fluxo completo do sistema, desde o cadastro do agricultor até o recebimento do alerta de queimada.
    * [Assistir à Demonstração Completa](https://youtu.be/_vyZwYXnD2c)

2.  **Explicação Técnica da API (Java & Spring Boot):** Uma análise detalhada da arquitetura do back-end, endpoints, lógica de serviço e interação com o banco de dados.
    * [Assistir à Explicação do Back-end Java](https://youtu.be/UCmo1AJ0etU)

3.  **Explicação Técnica do Pipeline de Dados (Python & Machine Learning):** Um mergulho no script Python, mostrando a coleta de dados do INPE, o processo de clusterização com Scikit-learn e o envio para a API.
    * [Assistir à Explicação do Pipeline Python](https://youtu.be/HWhRWa5lUiY)

## Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.