#FootballStatiscs

#Contexto

Estes ficheiros contêm uma API de estatísticas de futebol e um template de harness que pode ser reutilizado em outros projetos Java.Neste caso a API criada sera um exemplo para a harness que foi criada. As dependências e software utilizado são Java 21, Spring Boot, Maven, JUnit 5, Docker e LiquidJava.

#ESTRUTURA
-'src/main/java/pt/ul/fc/' onde se encontra a API
-'src/test/java/' onde ficam os testes
-'.github/workflows/maven.yml' define as verificaçoes no git
-'.pre-commit-config.yaml' define as verificaçoes antes do commit
Estes ficheiros contêm uma API de estatísticas de futebol e um template de harness que pode ser reutilizada em outros projetos Java.Neste caso a API criada será um exemplo para o uso da harness. As dependências e software utilizado são Java 21, Spring Boot, Maven, JUnit 5, Docker e LiquidJava.

#Como trabalhar no projeto
- Segue a estrutura existente. Mantém os controllers focados no http e a lógica de cálculo das estastísticas nos serviços.
- Ao corrigir um cálculo, acrescenta ou atualiza um teste que certifique que verifique se existe erros.
- Usa dados de testes locais para que oos testes sejam executáveis sem credenciais nem acesso à API externa de futebol.
- Tem em conta os contratos '@Refinement' ao alterar alguma lógica que estes verificam.
- Altera sempre e apenas os ficheiros necessários para resolver a tarefa e segue um fluxo de pull requests para o 'main'.

#Validação 
- corre 'mvn -B clean verify' na pasta onde esta o pom.xml para validar o build e os testes
-corre 'pre-commit run -all-files'
-sempre que usares '@Refinement', tens de correr a verificação do LiquidJava, seguindo os passos que estão no ficheiro '.github/workflows/maven.yml'
-Se houver alteração no DockerFile ou no empacotamento, verifica se a imagem é construida com 'docker build -t football-stats-api .'
-Indica no resumo final os comandos que executaste e os resultados
