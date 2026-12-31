# Selenium 4 com Java

Projeto de estudo. As 8 semanas estao implementadas. A etapa atual e a **Semana 8**: mini framework final.

## O que ja esta pronto nesta maquina

- JDK 17
- Google Chrome
- Mozilla Firefox
- Maven Wrapper (`mvnw.cmd`) — nao precisa instalar Maven no PATH

O Selenium Manager baixa o ChromeDriver e o GeckoDriver sozinho. Nao configure `webdriver.chrome.driver`.

## Semanas 1 a 6

- Semana 1: primeiro script e teste JUnit
- Semana 2: localizadores e interacoes
- Semana 3: esperas
- Semana 4: Actions API
- Semana 5: Page Object Model
- Semana 6: WebDriver BiDi

## Semana 7 — Selenium Grid

Leia:

- [Getting started with Grid](https://www.selenium.dev/documentation/grid/getting_started/)
- [Remote WebDriver](https://www.selenium.dev/documentation/webdriver/drivers/remote_webdriver/?lang=java)

No modo local, o teste cria o `ChromeDriver` na propria maquina. No Grid, o teste pede uma sessao para `http://localhost:4444` com `RemoteWebDriver`. O Grid abre o browser e devolve o controle.

Suba o Grid (baixa o jar na primeira vez):

```powershell
.\scripts\start-grid.ps1
```

A UI fica em [http://localhost:4444/ui](http://localhost:4444/ui).

Arquivos:

- `src/test/java/estudo/selenium/semana7/GridSupport.java` — confere se o Grid esta no ar
- `GridChromeTest.java` — formulario e login da Semana 5 pelo Grid
- `GridFirefoxTest.java` — o mesmo Grid abrindo Firefox

Se o Grid estiver parado, os testes da Semana 7 sao pulados. O restante da suite continua.

## Semana 8 — mini framework

A Semana 8 junta o que veio antes em uma aplicacao local:

- login, busca, formulario e logout
- Page Object
- esperas explicitas
- headless
- screenshot e HTML quando o teste falha
- um teste BiDi
- execucao local ou no Grid

A aplicacao fica em `src/main/resources/app`. Usuario: `demo`. Senha: `selenium4`.

Arquivos principais:

- `src/main/java/estudo/selenium/semana8/` — servidor local, driver e paginas
- `src/test/java/estudo/selenium/semana8/` — fluxos de login, busca, formulario e BiDi

## Como rodar

Script da Semana 1:

```powershell
.\mvnw.cmd -q compile exec:java
```

Todos os testes (Semana 7 e pulada se o Grid estiver parado):

```powershell
.\mvnw.cmd test
```

So a Semana 7, com o Grid no ar:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana7.**"
```

So a Semana 8, local:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana8.**"
```

Semana 8 no Grid:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana8.**" "-Dgrid.url=http://localhost:4444"
```

Headless:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana8.**" "-Dheadless=true"
```

## Exercicio da Semana 7

1. Suba o Grid e abra a UI.
2. Rode os testes da Semana 7 e veja as sessoes Chrome e Firefox.
3. Troque `ChromeOptions` por `FirefoxOptions` em `GridChromeTest` e rode de novo.
4. Pare o Grid e rode `.\mvnw.cmd test`. Confirme que a Semana 7 foi pulada.

## Exercicio da Semana 8

1. Rode a Semana 8 local.
2. Rode de novo com `-Dheadless=true`.
3. Suba o Grid e rode com `-Dgrid.url=http://localhost:4444`.
4. Em `buscaFiltraProdutos`, troque `grid` por `bidi` e confira o resultado.
5. Force uma falha e abra `target/screenshots`.
6. Explique o caminho: teste → Page Object → DriverFactory → Chrome local ou Grid.
