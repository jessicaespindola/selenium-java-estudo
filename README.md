# Selenium 4 com Java

Projeto de estudo. As Semanas 1 a 5 estao concluidas. A etapa atual e a **Semana 6**: WebDriver BiDi.

## O que ja esta pronto nesta maquina

- JDK 17
- Google Chrome
- Maven Wrapper (`mvnw.cmd`) — nao precisa instalar Maven no PATH

O Selenium Manager baixa o ChromeDriver sozinho. Nao configure `webdriver.chrome.driver`.

## Semanas 1 a 5

- Semana 1: primeiro script e teste JUnit
- Semana 2: localizadores e interacoes
- Semana 3: esperas
- Semana 4: Actions API
- Semana 5: Page Object Model

## Semana 6 — WebDriver BiDi

Leia:

- [WebDriver BiDi](https://www.selenium.dev/documentation/webdriver/bidi/?lang=java)
- [Console and logs](https://www.selenium.dev/documentation/guides/logging/?lang=java)
- [Network interception](https://www.selenium.dev/documentation/guides/network/?lang=java)

O WebDriver classico pergunta e espera a resposta. O BiDi abre um WebSocket: o browser avisa o teste quando aparece um `console.log`, um erro de JavaScript ou um request de rede.

Para ligar:

```java
options.setCapability("webSocketUrl", true);
```

Arquivos:

- `src/test/java/estudo/selenium/semana6/BidiChromeTest.java` — Chrome com BiDi
- `ConsoleLogTest.java` — console.log, erro de JS e falha se houver console.error
- `NetworkTest.java` — observa os requests do carregamento

## Como rodar

Script da Semana 1:

```powershell
.\mvnw.cmd -q compile exec:java
```

Todos os testes:

```powershell
.\mvnw.cmd test
```

So a Semana 6:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana6.**"
```

## Exercicio da Semana 6

1. Rode os testes da Semana 6.
2. Em `capturaConsoleLog`, troque o clique para `#consoleError` e leia o texto.
3. Em `falhaSeAPaginaEmitirErroNoConsole`, clique em `#consoleError` e veja o teste falhar.
4. Tire `webSocketUrl=true` e leia o erro.
5. Explique a diferenca entre WebDriver classico e BiDi.

Quando isso estiver claro, a Semana 7 entra em Selenium Grid.
