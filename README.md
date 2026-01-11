# 📈 Otimizador de Ciclo de Vendas (OCV)

O **OCV** é um ecossistema de Business Intelligence que integra Python e Java para a automação e análise de funis de vendas B2B. Este projeto é uma **extensão direta do ARM (Automatizador de Relatórios de Marketing)**, evoluindo de métricas de Ads para a análise estratégica de *Pipeline Velocity* e identificação de gargalos operacionais.

Converte dados brutos de CRM em dashboards dinâmicos e relatórios executivos em PDF, focando na redução de latência e otimização de fluxo de caixa em tempo real.

## 🚀 O Problema e a Solução

**Problema:** Equipes de Tech Sales e Gestores Comerciais perdem o timing de fechamento porque não conseguem visualizar onde os leads estão parados no funil. A análise manual de CRM é lenta e muitas vezes não aponta a causa raiz da demora nas propostas.

**Solução:** Um sistema híbrido que gera dados simulados, processa médias de latência via Python e entrega uma Interface Java que orquestra a abertura de dashboards interativos e a emissão de relatórios PDF com planos de ação sugeridos.

## 📂 Estrutura de Arquivos

Com base na arquitetura do projeto:

* **`gerador_vendas.py`**: Script Python que simula o pipeline comercial com 100+ leads e valores de contratos.
* **`analisador_ocv.py`**: O motor de BI. Processa o CSV e gera o dashboard interativo em HTML (Plotly) com sistema de saúde das etapas.
* **`gerador_relatorio.py`**: Gera o relatório executivo oficial em PDF, utilizando lógica de análise prescritiva.
* **`pipeline_vendas.csv`**: A base de dados central que alimenta o ecossistema.
* **`InterfaceOCV.java`**: O cockpit visual em Java Swing. Gerencia a execução dos scripts Python e centraliza a visualização dos resultados.
* **`INICIAR_PROJETO.bat`**: Script de automação para compilar e rodar todo o sistema com um clique.

## 🛠️ Ferramentas Utilizadas

* **Java (Swing/AWT)**: Para a interface administrativa e orquestração de processos do sistema.
* **Python (Pandas & Plotly)**: Para manipulação de dados complexos e visualizações interativas.
* **FPDF2**: Biblioteca Python para geração de documentos PDF profissionais.
* **CSV**: Fonte de dados leve para integração entre linguagens.

## 🧠 Desafios Superados

Diferente do projeto **ARM**, onde o foco era o ROAS, o maior desafio no **OCV** foi a **Multiprocidencialidade**. Desenvolvi uma lógica em Java capaz de disparar múltiplos scripts Python em sequência, aguardar a gravação dos arquivos em disco (`.html` e `.pdf`) e abrir os visualizadores nativos do sistema operacional sem conflitos de memória. Além disso, implementamos a hierarquia visual para que o gestor identifique o gargalo (fase Proposta) instantaneamente através de cores.

## 🏃 Como Rodar o Projeto

1.  Clone o repositório:
    ```bash
    git clone [https://github.com/BiaAbaaoud/Otimizador-Ciclo-Vendas](https://github.com/BiaAbaaoud/Otimizador-Ciclo-Vendas)
    ```
2.  Instale as dependências necessárias:
    ```bash
    pip install pandas plotly fpdf2
    ```
3.  Execute o arquivo `INICIAR_PROJETO.bat` ou realize o processo manual:
    * Gere os dados: `python gerador_vendas.py`
    * Compile o Java: `javac -encoding utf8 InterfaceOCV.java`
    * Rode a Interface: `java InterfaceOCV`

---
**Desenvolvedora:** [Bia Abaaoud](https://github.com/BiaAbaaoud)