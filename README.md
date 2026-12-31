# Selenium 4 com Java

Projeto de estudo. As Semanas 1 a 3 estao concluidas. A etapa atual e a **Semana 4**: Actions API.

## O que ja esta pronto nesta maquina

- JDK 17
- Google Chrome
- Maven Wrapper (`mvnw.cmd`) — nao precisa instalar Maven no PATH

O Selenium Manager baixa o ChromeDriver sozinho. Nao configure `webdriver.chrome.driver`.

## Semana 1 — o que foi estudado

Leia o [Getting started](https://www.selenium.dev/documentation/webdriver/getting_started/?lang=java).

Arquivos:

- `src/main/java/estudo/selenium/semana1/FirstScript.java`
- `src/test/java/estudo/selenium/semana1/WebFormTest.java`

## Semana 2 — localizadores e interacoes

Leia [Locator strategies](https://www.selenium.dev/documentation/webdriver/elements/locators/?lang=java).

Arquivos em `src/test/java/estudo/selenium/semana2/`.

## Semana 3 — esperas

Leia [Waiting strategies](https://www.selenium.dev/documentation/webdriver/waits/?lang=java).

Arquivos em `src/test/java/estudo/selenium/semana3/`.

## Semana 4 — Actions API

Leia:

- [Actions API](https://www.selenium.dev/documentation/webdriver/actions_api/?lang=java)
- [Mouse](https://www.selenium.dev/documentation/webdriver/actions_api/mouse/?lang=java)
- [Keyboard](https://www.selenium.dev/documentation/webdriver/actions_api/keyboard/?lang=java)
- [Wheel](https://www.selenium.dev/documentation/webdriver/actions_api/wheel/?lang=java)

`click()` e `sendKeys()` no elemento resolvem o caso simples. A Actions API controla mouse, teclado e scroll com mais precisao. Monte a cadeia e chame `perform()`.

O que esta semana cobre:

- Hover, double click, context click, drag and drop
- `keyDown` / `keyUp` com `Keys.SHIFT`
- `resetInputState()` quando tecla ou botao fica preso
- `scrollToElement` e `scrollByAmount`

Arquivos:

- `src/test/java/estudo/selenium/semana4/ChromeTest.java`
- `MouseActionsTest.java` — hover, double click, context click, drag and drop
- `KeyboardActionsTest.java` — SHIFT e resetInputState
- `WheelActionsTest.java` — scroll ate o iframe e o footer

## Como rodar

Script da Semana 1:

```powershell
.\mvnw.cmd -q compile exec:java
```

Todos os testes:

```powershell
.\mvnw.cmd test
```

So a Semana 4:

```powershell
.\mvnw.cmd test "-Dtest=estudo.selenium.semana4.**"
```

## Exercicio da Semana 4

1. Rode os testes da Semana 4.
2. No hover de the-internet, passe o mouse no segundo avatar e abra o perfil `user2`.
3. No teclado, digite `Ab` usando SHIFT so na primeira letra.
4. No scroll, confirme que o iframe comeca fora da viewport e entra depois de `scrollToElement`.
5. Explique por que a cadeia de Actions precisa de `perform()`.

Quando isso estiver claro, a Semana 5 entra em Page Object Model.
