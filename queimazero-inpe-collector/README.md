# QueimaZero - Data Pipeline
![Python](https://img.shields.io/badge/Python-3.9%2B-blue?logo=python)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

Este repositório contém o script Python responsável por atuar como o pipeline de dados do projeto **QueimaZero**. Sua função é coletar dados de focos de queimada em tempo real da fonte do INPE, processá-los, enriquecê-los com análises e enviá-los para a API Java central do ecossistema.

Este componente cumpre os requisitos da disciplina de **Computational Thinking using Python** da Global Solution FIAP.

## Funcionalidades Principais

- **Coleta de Dados via Web Scraping:** O script navega na página de dados do INPE para encontrar e baixar o arquivo CSV mais recente com os focos de queimada detectados nos últimos 10 minutos.
- **Processamento e Análise de Dados:** Utiliza a biblioteca `pandas` para ler e manipular os dados do CSV, extraindo informações essenciais como coordenadas e data/hora.
- **Classificação com Machine Learning:** Aplica o algoritmo de clusterização **DBSCAN** da biblioteca `scikit-learn` para agrupar focos de queimada geograficamente próximos. Com base no tamanho desses aglomerados, classifica a **intensidade** do evento como "baixa", "média" ou "alta".
- **Geocodificação Reversa:** Utiliza a biblioteca `geopy` para converter as coordenadas de latitude e longitude de cada foco no nome do município correspondente.
- **Integração com API:** Formata os dados processados em um payload JSON e os envia via requisição `POST` para o endpoint `/api/ponto-queimadas/batch` da API Java do QueimaZero, alimentando o sistema central com informações atualizadas.

## Tecnologias e Bibliotecas

- **Python 3.9+**
- **requests:** Para realizar requisições HTTP e baixar os dados.
- **pandas:** Para manipulação e análise dos dados em formato de DataFrame.
- **scikit-learn:** Para a aplicação do modelo de Machine Learning (DBSCAN).
- **geopy:** Para a conversão de coordenadas em localizações.
- **BeautifulSoup:** Para o parsing do HTML da página do INPE (web scraping).
- **numpy:** Para operações numéricas e de array.

## Pré-requisitos

- Python 3.9 ou superior instalado.
- Pip (gerenciador de pacotes do Python).
- A API Java do QueimaZero deve estar em execução para que o script possa enviar os dados.

## Instalação e Configuração

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/SEU_USUARIO/queimazero-data-pipeline.git](https://github.com/SEU_USUARIO/queimazero-data-pipeline.git)
    cd queimazero-data-pipeline
    ```

2.  **Crie um Ambiente Virtual (Recomendado):**
    ```bash
    python -m venv venv
    source venv/bin/activate  # No Windows: v