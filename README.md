# PROJETO_PTDA — Sistema de Gestão Desportiva e de Sócios

Aplicação desktop desenvolvida em **Java** com arquitetura em camadas (modelo de domínio, camada de acesso a dados **DAO**, persistência via **Hibernate** e interface gráfica **Swing**) para apoiar a gestão operacional, desportiva e administrativa de um clube.

## Funcionalidades Principais

* **Autenticação e Perfis de Acesso:** Login, registo, recuperação de palavra-passe (`PasswordHasher`) e gestão de sessão (`Sessao`), com dashboards dedicados para Administrador, Treinador, Sócio, Gestor de Campos, Gestor de Eventos e Gestor de Sócios.
* **Gestão Desportiva:** Gestão de equipas, escalões e plantéis (`Equipa`, `Escalao`, `Jogador`, `Treinador`), marcação e calendário de treinos, registo de presenças (`PresencaTreino`), agendamento de jogos, convocatórias (`Convocatoria`) e registo de resultados.
* **Gestão de Instalações e Agenda:** Consulta e gestão de campos (`Campo`), marcações e agenda geral (`Ecra_Agenda`).
* **Gestão de Sócios, Quotas, Notícias e Eventos:** Registo e gestão de sócios (`Socio`), controlo e detalhe de quotas (`Quota`), publicação e leitura de notícias (`Noticia`), eventos sociais (`EventoSocial`) e notificações (`Notificacao` / `SmsService`).

## Tecnologias e Estrutura do Projeto

* **Linguagem & UI:** Java, Java Swing (`.java` e `.form`)
* **Build & Dependências:** Apache Maven (`pom.xml`), `jcalendar-1.4`, `AbsoluteLayout`
* **Persistência:** Hibernate (`HibernateUtil.java`, `hibernate.cfg.xml`) e padrão `DAO` (`dao/`)
* **Organização (`src/main/java/com/mycompany/projeto_ptda`):**
  * Entidades de domínio (`Utilizador`, `Socio`, `Jogador`, `Treinador`, `Equipa`, `Escalao`, `Treino`, `Jogo`, `Convocatoria`, `Campo`, `Quota`, `Noticia`, `EventoSocial`, etc.)
  * Camada de dados em `dao/` (`GenericaDAO` e DAOs específicos por entidade)
  * Dashboards e ecrãs (`Dashboard*` e `Ecra_*`)

## Como Executar

1. Clona ou descarrega o repositório para a tua máquina.
2. Configura a ligação à base de dados em `src/main/resources/hibernate.cfg.xml` (e cria a respetiva base de dados caso ainda não exista).
3. Abre o projeto num IDE compatível com Maven (ex.: IntelliJ IDEA ou NetBeans) ou executa via terminal:
   ```bash
   mvn clean compile


## Autoria e Contribuição
Projeto académico desenvolvido em grupo no âmbito da unidade curricular Projeto em Desenvolvimento de Aplicações

A minha contribuição: Participação transversal no projeto, com maior impacto na implementação das regras de negócio, construção e manutenção dos DAOs (Hibernate) e na ligação funcional entre os ecrãs e a base de dados.

Equipa / Créditos: Dremar21, DiogoRebelo7, pereira123456, nicolasruchimura2.