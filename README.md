# 🛡️ Análise Antifraude de Documentos com Azure AI

Este projeto é a entrega do desafio da DIO para criar uma solução automatizada de análise de documentos utilizando o Azure AI Document Intelligence. O objetivo principal é extrair dados de faturas e recibos, avaliando a confiabilidade das informações para prevenir fraudes.

## 🚀 Tecnologias Utilizadas
 Java 21 Implementação robusta utilizando `HttpClient` para chamadas REST assíncronas e envio de binários (`octet-stream`).
 Azure Document Intelligence Serviço cognitivo para extração de pares de chave-valor e métricas de confiança (Confidence Scores).

## 🧠 Lógica de Prevenção a Fraudes
A arquitetura do projeto foi desenhada para atuar como uma primeira barreira de segurança em processos de BackOffice
1. Ingestão O sistema recebe um documento (PDF ou Imagem) e o envia via POST para o modelo `prebuilt-invoice` da Microsoft.
2. Extração de Metadados O Azure mapeia os campos (CNPJ, Valor Total, Data).
3. Métrica de Confiança (Confidence Score) O sistema utiliza a nota de precisão gerada pela IA. Documentos com manchas, edições digitais sobrepostas ou fontes inconsistentes recebem um score baixo. 
4. Gatilho de Segurança Qualquer campo crítico com score inferior a 0.80 aciona um alerta de possível fraude (adulteração), retendo o documento para verificação humana.

## ⚙️ Como executar
1. Clone o repositório.
2. Configure sua `AZURE_KEY` e `AZURE_ENDPOINT` na classe `ValidadorDocumentos.java`.
3. Adicione uma imagem de recibo na pasta com o nome `documento-suspeito.jpg`.
4. Compile e rode a aplicação
   ```bash
   javac ValidadorDocumentos.java
   java ValidadorDocumentos