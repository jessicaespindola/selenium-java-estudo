# Selenium 4 com Java

Projeto de estudo. A **Semana 1** esta concluida. A etapa atual e a **Semana 2**: localizadores e interacoes.

## O que ja esta pronto nesta maquina

- JDK 17
- Google Chrome
- Maven Wrapper (`mvnw.cmd`) — nao precisa instalar Maven no PATH

O Selenium Manager baixa o ChromeDriver sozinho. Nao configure `webdriver.chrome.driver`.

## Semana 1 — o que foi estudado

Leia o [Getting started](https://www.selenium.dev/documentation/webdriver/getting_started/?lang=java) e acompanhe os oito comandos:

1. Abrir o driver
2. Navegar
3. Ler informacao do browser
4. Definir espera
5. Encontrar elementos
6. Agir
7. Ler informacao do elemento
8. Fechar com `quit()`

Arquivos:

- `src/main/java/estudo/selenium/semana1/FirstScript.java`
- `src/test/java/estudo/selenium/semana1/WebFormTest.java`

## Semana 2 — localizadores e interacoes

Leia:

- [Locator strategies](https://www.selenium.dev/documentation/webdriver/elements/locators/?lang=java)
- [Alerts](https://www.selenium.dev/documentation/webdriver/interactions/alerts/?lang=java)
- [Frames](https://www.selenium.dev/documentation/webdriver/interactions/frames/?lang=java)
- [Windows](https://www.selenium.dev/documentation/webdriver/interactions/windows/?lang=java)

O que esta semana cobre:

- `By.id`, `By.name`, `By.cssSelector`, `By.xpath`, `By.linkText`
- Relative locators: `above`, `below`
- `click`, `sendKeys`, `clear`, `getText`, `getAttribute`, `isDisplayed`, `isSelected`, `isEnabled`
- `Select`, checkbox, radio
- Alert, prompt, iframe, nova aba
- Login em um site de pratica

Arquivos:

- `src/test/java/estudo/selenium/semana2/ChromeTest.java` — abre e fecha o Chrome
- `LocatorsTest.java` — o mesmo campo por id, name, CSS e XPath
- `RelativeLocatorTest.java` — password abaixo do campo de texto
- `FormControlsTest.java` — select, checkbox, radio, disabled, readonly
- `AlertsFramesWindowsTest.java` — alert, prompt, iframe, aba
- `LoginTest.java` — login em the-internet.herokuapp.com

## Como rodar

Script da Semana 1:

```powershell
.\mvnw.cmd -q compile exec:java
```

Todos os testes:

```powershell
.\mvnw.cmd test
```

So a Semana 2:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana2.**"
```

## Exercicio da Semana 2

1. Rode os testes da Semana 2.
2. Em `LocatorsTest`, ache o botao Submit por CSS e por XPath.
3. Troque o relative locator para achar o textarea abaixo do password.
4. No login, use uma senha errada e confira a mensagem de erro (`#flash`).
5. Explique qual locator voce escolheria para o campo de texto do formulario e por que.

Quando isso estiver claro, a Semana 3 entra em esperas explicitas.
