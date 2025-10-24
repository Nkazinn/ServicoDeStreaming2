# Plataforma de Streaming

## Status do projeto
- Em desenvolvimento

## Tecnologias que serão aplicadas

- **Linguagem:** Java  
- **IDE:** Apache NetBeans IDE 13  
- **Banco de Dados:** MySQL  
- **Tipo:** Sistema Multiplataforma  

## Time de Desenvolvimento
- No momento somente eu: **Duwann**

## Objetivo do software 
O objetivo da **Plataforma de Streaming** é criar um espaço onde os usuários encontrem tudo em um único aplicativo de forma simples.  
O sistema visa oferecer a experiência de assistir e ler sem precisar trocar de aplicativos, além de permitir que os usuários contribuam com sugestões para o catálogo e etc.

## Funcionalidades do Sistema

**Login e Permissões:**
- Acesso restrito a usuários autorizados.

**Busca no Catálogo:**
- Busca por livros, animes, séries e mangás. Caso não encontre, o usuário pode enviar uma sugestão para adicionarmos.

**Avaliação por Notas:**
- Usuários avaliam livros, séries e animes com notas.

**Críticas e Sugestões:**
- Usuários podem sugerir adições ao catálogo e enviar críticas sobre o app.

## Funcionalidades Futuras

**Área de Comentários:**
- Usuários poderão comentar em episódios, séries, livros e animes, interagindo entre si.

**Lista de Favoritos:**
- Opção para salvar conteúdos favoritos.

**Mais Melhorias:**
- Outras funções serão adicionadas com base no feedback dos usuários.

---

## Refatorações e Evolução do Projeto

Durante o desenvolvimento, o código passou por várias etapas de **refatoração** e **modernização**, com foco em arquitetura limpa e aplicação dos princípios **SOLID**.

### 🧩 Etapa 6 – Aplicação dos princípios SOLID

- **Service/**: novas classes para concentrar a lógica de negócio, retirando-a das Views.  
- **Validacao/**: classes criadas para tratar exclusivamente das validações.  
- **View/**: telas Swing simplificadas, agora apenas chamam Services e Validators.  
- **Persistence/Criptografia.java**: troca de MD5 por SHA, garantindo segurança e responsabilidade única.  
- **DAO/**: mantiveram a responsabilidade de acesso a dados, com ajustes pontuais para integração com os Services.  

Essas mudanças deixaram o sistema **mais organizado, reutilizável e fácil de manter**, preparando o código para futuras expansões e integração com o ambiente web.

---

### 🚀 Etapa 9 – Atualização para Spring REST

Nesta etapa, o projeto foi **migrado para o framework Spring**, adotando o padrão **RESTful API** para comunicação entre cliente e servidor.  

**Principais melhorias:**
- Substituição de controladores Swing por **Controllers REST** do Spring.  
- Criação de **endpoints HTTP** para as principais entidades (usuários, catálogo, avaliações, sugestões).  
- Integração com o banco de dados via **Spring Data JPA**, mantendo a persistência em MySQL.  
- Estrutura do projeto reorganizada em camadas (`Controller`, `Service`, `Repository`, `Model`).  

---

## 🧠 Conclusão

A **Plataforma de Streaming** segue em constante evolução, buscando sempre aprimorar a arquitetura, a experiência do usuário e a qualidade do código.  
O objetivo final é oferecer uma plataforma completa e acessível para consumo e interação com conteúdos multimídia.

---

📌 *Desenvolvido por [Duwann](#) — Projeto acadêmico e pessoal em constante aprimoramento.*
web.