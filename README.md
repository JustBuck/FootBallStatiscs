# Football Stats API

API REST desenvolvida em **Java** com **Spring Boot** para consulta, processamento e análise de estatísticas de futebol. 

Este projeto é desenvolvido com o auxílio de agentes de Inteligência Artificial (guiados por regras definidas em `AGENTS.md`), assegurando a qualidade, fiabilidade e segurança do código através de pipelines rigorosos de testes automatizados, *pre-commit hooks* e análise estática com **LiquidJava**, para teste de desempenho será usado o recurso built-in do Java *Java Flight Recorder*. 

---

## Arquitetura e Stack Tecnológica

* **Linguagem:** Java 21
* **Framework Web:** Spring Boot (Spring Web)
* **Gestão de Dependências e Build:** Apache Maven (`pom.xml`)
* **Testes:** JUnit 5 / Spring Boot Test
* **Análise Estática e Verificação:** LiquidJava (Refinement Types)
* **Controlo de Qualidade:** Pre-commit hooks
* **Containerização:** Docker (ambiente Linux)
* **Profiling:** Java Flight Recorder (Built-in)
* **Desenvolvimento Assistido por IA:** Codex (`AGENTS.md`)

**o que faz:** Quando recebe GET /api/stats, o StatsController chama o StatsService, que calcula as estatísticas a partir dos resultados que estão em memória e devolve um TeamStats. A framework do Sping Boot converte esse objeto num JSON na resposta.

---

## Razão de utilização
- Docker, Estamos mais familiarizados com o docker, além de ser muito prático e rápido de utilização individual.
- LiquidJava, Dado na aula, perfeito para testes estásticos de código java
- Java Flight Recorder, Built-In do java mais fácil para uso direto, uma vez que é demandado a IA o uso para verificação de desempenho, assim não é necessário mais dependências no pom.xml, nem instalações.

---

## Limitações
- Docker não é executado automaticamente, sendo necessário testes manuais.

---

## Estrutura de Branches (Git Workflow)

O repositório segue um fluxo colaborativo dividido em branches individuais para evitar conflitos durante o desenvolvimento:

* `main` — Código estável, testado e verificado pelo LiquidJava.
* `fc65647` — Branch de desenvolvimento (Ricardo Ferreira).
* `fc65668` — Branch de desenvolvimento (Tomás Martins).
* `docker-correction` — Branch de correção (teste).
* `codex/football-stats-api` — Branch de desenvolvimento (Codex).

> **Regra:** Nenhuma alteração entra na `main` sem passar pelos testes unitários (`mvn test`) e pela verificação estática.

---

## Executar e testar a API localmente

Na raiz do projeto, com Java 21 e Maven instalados, executa os testes,
gera o JAR e arranca a aplicação.

```powershell
mvn -B clean verify
java -jar target/football-stats-api-0.1.0-SNAPSHOT.jar
```

Com a aplicação em execução, abre outro terminal e faz o pedido.

```powershell
curl.exe -i http://localhost:8080/api/stats
```

O endpoint devolve HTTP 200 e o seguinte JSON para quatro jogos de exemplo
guardados em memória. Cada vitória vale 3 pontos, cada empate vale 1 e cada
derrota vale 0.

```json
{"wins":2,"draws":1,"losses":1,"points":7}
```

## Profiling local com Java Flight Recorder

Na raiz do projeto, com Java 21 e Maven instalados, gera o JAR e arranca
a aplicação com a gravação ativa.

```powershell
mvn -B clean verify
java "-XX:StartFlightRecording=settings=profile,filename=football.jfr,dumponexit=true" -jar target/football-stats-api-0.1.0-SNAPSHOT.jar
```

Faz vários pedidos ao endpoint que queres analisar. Depois para a aplicação
com `Ctrl+C` para guardar a gravação e abre `football.jfr` no JDK Mission Control.

## Verificar a execução com Docker

Noutra máquina com Docker, clona o repositório, seleciona a branch que queres
testar e corre estes comandos na raiz do projeto:

```bash
docker build -t football-stats-api .
docker run --rm -p 8080:8080 football-stats-api
```

Faz um pedido a um endpoint da API em `http://localhost:8080` e confirma
que devolve o estado HTTP e os dados esperados.

## Proteção da branch main

As alterações à main entram por pull request. O ruleset Protect Main
exige que o check Build and Test passe antes do merge. Esse check
executa o build e os testes com Maven e a análise estática com LiquidJava. 

## Como testar e reproduzir o projeto pela pasta ZIP
1. **Descompactar o ZIP** extrai o ficheiro'.zip' para uma pasta nova no teu computador
2. **Abrir o terminal** Vai através da linha de comandos até à pasta onde se encontra o 'pom.xml'
3. **Executar a verificação do maven** Corre o seguinte comando para compilar o código, executar os testes unitários e validar as anotações do LiquidJava : mvn -B clean verify 
4. **Resultado esperado** Deverá aparecer a mensagem de sucesso **'BUILD SUCESS'**, confirmando que todo o fluxo e restrições estáticas estão operacionais
  


