# Selenium 4 com Java

Projeto de estudo. As Semanas 1 e 2 estao concluidas. A etapa atual e a **Semana 3**: esperas.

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

Arquivos em `src/test/java/estudo/selenium/semana2/`:

- `ChromeTest.java`, `LocatorsTest.java`, `RelativeLocatorTest.java`
- `FormControlsTest.java`, `AlertsFramesWindowsTest.java`, `LoginTest.java`

## Semana 3 — esperas

Leia [Waiting strategies](https://www.selenium.dev/documentation/webdriver/waits/?lang=java).

O problema: a pagina ainda nao esta pronta e o Selenium age cedo demais. `Thread.sleep` chuta um tempo. Implicit wait, `WebDriverWait` e `FluentWait` esperam uma condicao.

Regras desta semana:

- Implicit wait vale para a sessao inteira e so espera o elemento existir
- Explicit wait espera uma condicao: visivel, clicavel, texto, invisivel
- Fluent wait e um explicit wait com polling e excecoes ignoradas
- Nao misture implicit wait com explicit wait

Arquivos:

- `src/test/java/estudo/selenium/semana3/ChromeTest.java` — Chrome sem implicit wait
- `src/test/java/estudo/selenium/semana3/WaitsTest.java` — falha imediata, implicit, explicit, fluent, ExpectedConditions e AJAX

## Como rodar

Script da Semana 1:

```powershell
.\mvnw.cmd -q compile exec:java
```

Todos os testes:

```powershell
.\mvnw.cmd test
```

So a Semana 3:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana3.**"
```

## Exercicio da Semana 3

1. Rode os testes da Semana 3.
2. Em `buscaImediataFalhaQuandoACaixaAindaNaoExiste`, explique por que `NoSuchElementException` aparece.
3. No teste do campo revelado, troque `isDisplayed` por uma busca imediata e veja a falha.
4. No carregamento AJAX, baixe o timeout de 10s para 1s e leia o erro do `WebDriverWait`.
5. Explique por que implicit wait sozinho nao basta para o campo `#revealed`.

Quando isso estiver claro, a Semana 4 entra em Actions API.
