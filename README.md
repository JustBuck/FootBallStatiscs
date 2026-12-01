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

---

## Estrutura de Branches (Git Workflow)

O repositório segue um fluxo colaborativo dividido em branches individuais para evitar conflitos durante o desenvolvimento:

* `main` — Código estável, testado e verificado pelo LiquidJava.
* `fc65647` — Branch de desenvolvimento (Ricardo Ferreira).
* `fc65668` — Branch de desenvolvimento (Tomás Martins).

> **Regra:** Nenhuma alteração entra na `main` sem passar pelos testes unitários (`mvn test`) e pela verificação estática.

---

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

```powershell
docker build -t football-stats-api .
docker run --rm -p 8080:8080 football-stats-api
```

Faz um pedido a um endpoint da API em `http://localhost:8080` e confirma
que devolve o estado HTTP e os dados esperados.
  


