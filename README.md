# Aluguel de Veículos

O CarRental System é uma aplicação web constrúida para o Trabalho Interdisplicar do curso de Engenharia de Software da PUC Minas, voltada para pequenas e médias locadoras independentes. Ele centraliza todo o ciclo de locação — da visualização dos veículos e reserva pelo cliente à gestão administrativa da frota e dos contratos — reduzindo a fragmentação de ferramentas e aumentando a eficiência operacional.

Construído com Java 17, Spring Boot, Thymeleaf e MySQL, o sistema oferece portal do cliente, telas de atendimento e um painel administrativo. A proposta é disponibilizar uma solução acessível, dinâmica e integrada, com foco em clareza para o usuário e controle para o gestor.

## Integrantes

* Caio César Falinacio dos Santos
* Gabriel de Souza Aredes Coelho
* Pedro Henrique Matos Pinto
* Guilherme Francisco Costa
* Henrique Lobo Leite Neves

## Professor

* Prof.Eveline
* Prof.Juliana

## Instruções de utilização

Pré-requisitos
- Java 17 instalado e `JAVA_HOME` apontando para o JDK 17
- MySQL 8 em execução (local ou remoto)

Configuração do banco de dados
- Por padrão, a aplicação usa `jdbc:mysql://localhost:3306/db_carrental?createDatabaseIfNotExist=true` com usuário `root` e senha vazia
- Para personalizar, defina as variáveis de ambiente antes de executar:
  - `SPRING_DATASOURCE_URL`
  - `SPRING_DATASOURCE_USERNAME`
  - `SPRING_DATASOURCE_PASSWORD`
  - `SERVER_PORT` (porta padrão `8081`)
- Na primeira execução, a tabela `usuario` é criada via `schema.sql`; demais tabelas são geradas pelo JPA

Instalação e execução (macOS/Linux)
- Acesse `src/back`
- Instale e rode em desenvolvimento com o Maven Wrapper:
  - `./mvnw spring-boot:run`
- Para gerar o artefato:
  - `./mvnw clean package`
  - `java -jar target/app-0.0.1-SNAPSHOT.jar`

Execução (Windows)
- `mvnw.cmd spring-boot:run`
- Para o JAR: `java -jar target/app-0.0.1-SNAPSHOT.jar`

Acesso à aplicação
- Home: `http://localhost:8081/`
- Login: `http://localhost:8081/login`
- Cadastro de cliente: `http://localhost:8081/cadastro-cliente`

Credenciais padrão
- Usuário: `admin@gmail.com`
- Senha: `Admin123`

Testes
- Execute: `./mvnw test`

Mais detalhes
- Para visão geral do projeto, consulte `docs/README.md`

## Histórico de versões

* 0.1.1
    * CHANGE: Atualização das documentações (docs e README). Código permaneceu inalterado.
* 0.1.0
    * Implementação do fluxo de login e cadastro de cliente (Spring Security) e criação automática do admin.
    * Painel administrativo e páginas principais (home, login, cadastro) com Thymeleaf.
    * CRUD de veículos e upload de imagens.
    * Gestão de contratos com estados `PENDENTE`, `APROVADO` e `FINALIZADO`, incluindo telas: `contratos-pendentes`, `visualizar-ativos` e `visualizar-finalizados`.
    * Integração com MySQL, `schema.sql` inicial e criação automática de tabelas via JPA.
* 0.0.1
    * Modelagem inicial do processo de negócio (BPMN) e definição de escopo.
