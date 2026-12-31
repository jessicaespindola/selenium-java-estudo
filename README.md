# Selenium 4 com Java

Projeto de estudo. As Semanas 1 a 4 estao concluidas. A etapa atual e a **Semana 5**: Page Object Model.

## O que ja esta pronto nesta maquina

- JDK 17
- Google Chrome
- Maven Wrapper (`mvnw.cmd`) — nao precisa instalar Maven no PATH

O Selenium Manager baixa o ChromeDriver sozinho. Nao configure `webdriver.chrome.driver`.

## Semanas 1 a 4

- Semana 1: primeiro script e teste JUnit
- Semana 2: localizadores e interacoes
- Semana 3: esperas
- Semana 4: Actions API

## Semana 5 — Page Object Model

Leia [Page object models](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/).

A pagina concentra locators e acoes. O teste so descreve o fluxo e faz as asserts.

O que esta semana cobre:

- Uma classe por pagina: `LoginPage`, `SecurePage`, `WebFormPage`, `SubmittedFormPage`
- `BasePage` com espera explicita
- `DriverFactory` + `config.properties` (URL, headless, timeout, tamanho da janela)
- Screenshot e HTML em `target/screenshots` quando o teste falha

Arquivos:

- `src/main/resources/config.properties`
- `src/main/java/estudo/selenium/semana5/`
- `src/test/java/estudo/selenium/semana5/LoginPageTest.java`
- `src/test/java/estudo/selenium/semana5/WebFormPageTest.java`

Headless:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana5.**" "-Dheadless=true"
```

## Como rodar

Script da Semana 1:

```powershell
.\mvnw.cmd -q compile exec:java
```

Todos os testes:

```powershell
.\mvnw.cmd test
```

So a Semana 5:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana5.**"
```

## Exercicio da Semana 5

1. Rode os testes da Semana 5.
2. Rode de novo com `"-Dheadless=true"` e confirme que passa sem abrir janela.
3. Quebre `loginValidoAbreAreaSegura` de proposito e veja o PNG e o HTML em `target/screenshots`.
4. Mova um locator do teste para a pagina, se ainda houver algum no teste.
5. Explique por que o teste nao deve chamar `By.id("username")` direto.

Quando isso estiver claro, a Semana 6 entra em WebDriver BiDi.
