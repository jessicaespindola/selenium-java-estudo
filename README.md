# Selenium 4 com Java

Projeto de estudo. A **Semana 1** esta concluida: ambiente, primeiro script e primeiro teste.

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

Arquivos desta semana:

- `src/main/java/estudo/selenium/semana1/FirstScript.java` — script solto, para ver o Chrome trabalhar
- `src/test/java/estudo/selenium/semana1/WebFormTest.java` — o mesmo fluxo como teste JUnit 5

## Como rodar

No PowerShell, dentro desta pasta:

```powershell
.\mvnw.cmd -q compile exec:java
```

O Chrome abre, preenche o formulario de exemplo do Selenium e fecha. No terminal aparece o titulo e a mensagem `Received!`.

Para rodar o teste:

```powershell
.\mvnw.cmd test
```

O teste passa quando o titulo e `Web form` e a mensagem e `Received!`.

## Exercicios da Semana 1 — feitos

1. Script e teste rodaram com sucesso.
2. O texto enviado passou de `Selenium` para `Semana 1`. O formulario continua respondendo `Received!`.
3. O locator `By.id("message")` foi trocado por um id inexistente. O Selenium lancou `NoSuchElementException`. A mudanca foi desfeita.
4. Diferenca entre script e teste:
   - `FirstScript` e um programa com `main`. Ele imprime o resultado e termina.
   - `WebFormTest` e um teste JUnit 5. `@BeforeEach` abre o Chrome, `@Test` faz as asserts, `@AfterEach` fecha o browser mesmo se o teste falhar. O Maven (`.\mvnw.cmd test`) decide se passou ou falhou.

Proximo passo: Semana 2 — localizadores CSS, XPath e relative locators.
