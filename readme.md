# Projeto QueimaZero: Ecossistema de Alerta de Queimadas
![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![Python](https://img.shields.io/badge/Python-3.9%2B-blue?logo=python)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

Repositório central do **QueimaZero**, uma solução completa para monitoramento, análise e alerta de queimadas, desenvolvida para a **Global Solution 2025 da FIAP** sob o tema "Eventos Extremos".

## Índice

- [Visão Geral do Projeto](#visão-geral-do-projeto)
- [Arquitetura do Ecossistema](#arquitetura-do-ecossistema)
- [Estrutura do Repositório](#estrutura-do-repositório)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Configuração e Execução](#configuração-e-execução)
- [Como Executar o Sistema Completo](#como-executar-o-sistema-completo)
- [Demonstrações em Vídeo](#demonstrações-em-vídeo)
- [Contribuindo](#contribuindo)
- [Licença](#licença)

---

## Visão Geral do Projeto

O **QueimaZero** é um sistema ponta-a-ponta projetado para proteger pequenos agricultores dos impactos de incêndios florestais. A solução funciona como um sistema de alerta antecipado que ingere dados de focos de queimada do INPE, os processa para determinar níveis de risco e notifica proativamente os agricultores cadastrados que se encontram em áreas de perigo.

Este projeto integra múltiplas tecnologias para criar um fluxo de dados coeso, desde a coleta de dados de satélite até a entrega de um alerta no celular do usuário.

## Arquitetura do Ecossistema

O sistema é composto por três componentes principais que se comunicam via API REST e Webhooks. A arquitetura foi desenhada para ser modular e escalável.

![Arquitetura QueimaZero](https://i.imgur.com/11onbaS.png)

## Estrutura do Repositório

Este repositório é um monorepo que contém todos os componentes da solução:

```
/
├── queimazero-api/             # Back-end: API REST em Java e Spring Boot
├── queimazero-data-pipeline/   # Script em Python para coleta e análise de dados
└── queimazero-portal/          # Front-end: Portal institucional em HTML/CSS/JS
```

## Tecnologias Utilizadas

| Componente | Tecnologias Principais |
| :--- | :--- |
| **Back-end (API)** | Java 17, Spring Boot, Spring Data JPA, Hibernate, MySQL, Telegram API |
| **Data Pipeline** | Python, Pandas, NumPy, Scikit-learn (DBSCAN), Requests, BeautifulSoup |
| **Front-end** | HTML5, CSS3, JavaScript |
| **Chatbot** | IBM Watson Assistant |

## Configuração e Execução

### Pré-requisitos Gerais
- Git
- Java 17+ (JDK) & Maven 3.x+
- Python 3.9+ & Pip
- MySQL Server

---

### 1. Back-end (API Java)

A API é o cérebro do sistema e deve ser executada primeiro.

```bash
# Navegue até o diretório da API
cd queimazero-api

# Configure seu banco de dados e token do Telegram
# no arquivo `src/main/resources/application.properties`

# Compile e execute a aplicação
./mvnw spring-boot:run
```
A API estará rodando em `http://localhost:8080`.

---

### 2. Data Pipeline (Script Python)

Este script coleta, processa e envia os dados de queimadas para a API.

```bash
# Navegue até o diretório do pipeline
cd queimazero-data-pipeline

# Crie e ative um ambiente virtual (recomendado)
python -m venv venv
source venv/bin/activate  # No Windows: venv\Scripts\activate

# Instale as dependências
pip install -r requirements.txt 
# (Lembre-se de criar um arquivo requirements.txt com as bibliotecas usadas)

# Execute o script
python main.py # (ou o nome do seu arquivo principal)
```

---

### 3. Front-end (Portal Institucional)

O portal é um site estático que pode ser aberto diretamente no navegador ou servido por um servidor web simples.

```bash
# Navegue até o diretório do portal
cd queimazero-portal

# Abra o arquivo `index.html` em seu navegador de preferência.
# Ou use um servidor local para visualizar corretamente
python -m http.server 8000
```
O portal estará acessível em `http://localhost:8000`.

## Como Executar o Sistema Completo

Para ver o fluxo completo em ação, siga esta ordem:
1.  **Inicie o Banco de Dados** MySQL.
2.  **Execute a API Java** (`queimazero-api`). Ela ficará aguardando requisições.
3.  **Abra o Portal** (`queimazero-portal`) e cadastre um agricultor de teste usando o Chatbot.
4.  **Execute o Script Python** (`queimazero-data-pipeline`) para simular a chegada de novos dados de queimada.
5.  **Verifique** o console da API Java e o canal do Telegram para ver o alerta sendo processado e enviado.

## Demonstrações em Vídeo

Para uma visão geral e técnica do projeto, confira os vídeos abaixo:

1.  **Demonstração Completa (End-to-End):** Um resumo visual de 1 minuto mostrando o fluxo completo do sistema.
    * [Assistir à Demonstração Completa](https://www.youtube.com/watch?v=FU3FFDn4lN4)

2.  **Explicação Técnica da API (Java & Spring Boot):** Uma análise detalhada da arquitetura do back-end.
    * [Assistir à Explicação do Back-end Java](https://youtu.be/UCmo1AJ0etU)

3.  **Explicação Técnica do Pipeline de Dados (Python & Machine Learning):** Um mergulho no script Python.
    * [Assistir à Explicação do Pipeline Python](https://youtu.be/HWhRWa5lUiY)

## Contribuindo

Pull requests são bem-vindos! Para mudanças maiores, por favor, abra uma issue primeiro para discutir o que você gostaria de mudar.

## Licença

Este projeto está sob a licença MIT.