# Findit - Etapa 4

Versão integrada: CRUD completo de publicações, filtros por tipo e data, calendário de ocorrências, perfil e solicitações de devolução.

## Tecnologias
- Java 17 e Spring Boot
- Spring MVC, Spring Data JPA e Thymeleaf
- MySQL, HTML, CSS e Bootstrap 5

## Como executar
1. Instale Java 17, Maven e MySQL.
2. Inicie o MySQL. A aplicação cria o banco `findit` se o usuário tiver permissão.
3. Confira `src/main/resources/application.properties`. O padrão usa usuário `root` e senha vazia.
4. Na pasta desta etapa, execute `mvn spring-boot:run`.
5. Abra http://localhost:8080.

Para configurar o banco sem editar o arquivo, defina `DB_URL`, `DB_USER` e `DB_PASSWORD` como variáveis de ambiente.

Cada pasta Etapa_1 a Etapa_4 é um projeto completo e independente. Use a etapa correspondente ao avanço do grupo.
