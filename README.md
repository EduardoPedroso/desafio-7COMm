# Desafio de Automação - API e UI

Este projeto contém a automação de testes para um sistema de login com diferentes perfis de usuário, implementado em **Java**, utilizando **JUnit 5**, **Selenium WebDriver** para UI, **RestAssured** para API e **WireMock** para simulação de APIs.

---

## **Estrutura do Projeto**

```
src/
 ├── main/java
 ├── test/java
 │    ├── tests/api/base       -> Base das APIs (WireMock, RestAssured)
 │    ├── tests/api/routes     -> Endpoints da API
 │    ├── tests/api/stubs      -> Stubs WireMock
 │    ├── tests/api/tests      -> Testes de API
 │    ├── tests/ui/base        -> Base dos testes UI
 │    ├── tests/ui/pages       -> Page Objects
 │    ├── tests/ui/tests       -> Testes de UI
 ├── resources
      └── test.properties      -> Configurações de ambiente
```

---

## **Tecnologias e Ferramentas**

- **Java 17+**
- **JUnit 5**
- **Selenium WebDriver**
- **WebDriverManager** (gerenciamento automático do driver)
- **RestAssured** (teste de APIs REST)
- **WireMock** (mock/stub de endpoints)
- **Maven** (gerenciamento de dependências e execução dos testes)

---

## **Configuração do Projeto**

1. **Clonar o repositório**:

```bash
git clone https://github.com/EduardoPedroso/desafio-7COMm.git
cd desafio-7COMm
```

2. **Configurar o Java e Maven**:

- Certifique-se de ter **Java 17+** instalado
- Certifique-se de ter **Maven** instalado

3. **Configurações do arquivo `test.properties`**:

```properties
base.url=http://localhost:8089
ui.base.url=http://localhost:8080
timeout.seconds=5
```

- **base.url** → URL base das APIs simuladas pelo WireMock
- **ui.base.url** → URL base para testes de UI
- **timeout.seconds** → timeout padrão para `WebDriverWait`

---

## **Como Executar**

### **Testes de API**

```bash
mvn clean test -Dtest=LoginApiTest
```

- Executa todos os testes de API com WireMock rodando localmente na porta 8089
- Testes incluem:
    - **Login válido** (`200 OK`)
    - **Usuário bloqueado** (`423`)
    - **Perfil VISITOR tentando acessar recurso restrito** (`403`)

### **Testes de UI**

```bash
mvn clean test -Dtest=LoginUiTest
```

- Executa testes de UI usando Selenium WebDriver
- Testes incluem:
    - **Login com usuário válido** (verifica dashboard)
    - **Login de usuário bloqueado** (verifica mensagem de erro)
    - **Login de usuário VISITOR** (verifica restrição de acesso)

> **Observação:** Os testes de UI estão configurados para rodar com **Chrome** via WebDriverManager.
---

## **Estrutura de Testes**

### **API**

- **BaseApiSetup** → inicializa WireMock e RestAssured
- **LoginStub / DashboardStub** → cenários de resposta simulados
- **LoginApiTest** → valida todos os cenários de login

### **UI**

- **BaseUiTest** → inicializa o WebDriver
- **LoginPage** → Page Object para a tela de login
- **DashboardPage** → Page Object para a tela de dashboard
- **LoginUiTest** → valida fluxos de login e restrições de acesso

---

## **Observações**

- Todos os testes de API são **automatizados e isolados**, não dependem de um backend real.
- As APIs são simuladas com **WireMock**, permitindo testar todos os fluxos (sucesso, bloqueio, acesso restrito).
- As URLs podem ser alteradas no `test.properties` conforme necessidade.
- `WebDriverWait` é usado para garantir que os elementos da UI estejam carregados antes da interação.

> **Nota sobre a execução do desafio de automação:**
> 
> **API**: Não foi fornecida nenhuma API real para consumo.
Os testes de API foram implementados e podem ser executados utilizando o WireMock para simulação das respostas.
>
>**UI**: Não foi fornecido nenhum frontend real para ser testado com Selenium.
Consequentemente, os testes de UI não poderão ser executados em um ambiente real e, se rodados, irão falhar por falta de elementos e páginas.
>
>Portanto, a automação de API está funcional com mocks, enquanto a automação de UI serve como estrutura/implementação, mas sem possibilidade de execução prática no cenário atual.
---

## **Contato**

Desenvolvido por: **Eduardo Pedroso**  
Email: dudupedroso0@gmail.com

