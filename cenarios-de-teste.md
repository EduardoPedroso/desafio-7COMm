## Resposta: Parte A – Análise e Planejamento de Testes

### Análise dos 8 Casos de Teste Fornecidos

**Caso 1: Login válido (USER)**

Pontos importantes:
- Cobre o "caminho feliz" básico
- Considera performance (≤ 5s)
- Valida múltiplas camadas (UI + API)
- Verifica elementos visuais e redirecionamento

 Melhorias sugeridas:
- Faltou validar conteúdo específico do USER vs ADMIN
- Poderia verificar permissões de menu/recursos
---
**Caso 2: Login inválido (senha errada)**

Pontos importantes:

- Teste negativo essencial
- Valida mensagem de erro e status code

Melhorias sugeridas:
- Não cobre usuário inexistente (só senha errada)
- Poderia testar diferentes mensagens para "usuário não existe" vs "senha errada"
---
**Caso 3: Login com perfil VISITOR**
Pontos importantes:

- Cenário de permissão
- Testa controle de acesso por perfil
- Validação de retorno específico

Melhorias sugeridas:
- Não é validado se VISITOR tem acesso a alguma página específica
---
**Caso 4: Bloqueio após 3 tentativas**

Pontos importantes:
- Cenário de segurança crítico

- Teste de regra de negócio

- Valida múltiplas camadas (API + DB + UI)


Melhorias sugeridas:

- Não testa tempo de bloqueio (temporário vs permanente)

- Não verifica se contador reseta após sucesso
---
**Caso 5: Tempo de carregamento ≤ 5s**

Pontos importantes:

- Requisito não-funcional importante
---
**Caso 6: Concorrência de logins**

Pontos fortes:

- Importante para validar acesso de vários usuários

Melhorias sugeridas:

- Número 20 é meio arbitrário (poderia parametrizar)

- Não testa concorrência no mesmo usuário
---
**Caso 7: Integridade de auditoria**

Pontos importantes:

- Teste de qualidade de dados

- Previne riscos de integridade referencial
---
**Caso 8: Idempotência em criação**

Pontos importante:
- Teste de design de API importante
- Valida comportamento de UPSERT
- Boa prática para APIs RESTful

Melhorias sugeridas:

- Não especifica qual endpoint (login? criação de usuário?)
---
### Pontos de melhoria gerais:
**Faltam alguns cenários que considero importantes e bem comuns em telas de Login:**

- Recuperar senha

- "Lembrar-me" (persistência de login)

- Testes de internacionalização (mensagens em múltiplos idiomas se o sistema tiver)
  
**Algumas informações que considero importantes e também não estão presentes**
- Identificadores únicos (ajudam em ferramentas de gestão na rastreabilidade e métricas);

- A informação de Severidade/Criticidade (auxiliam na priorização do caso de teste e também na gestão de riscos)

---

---
## Respostas SQL - Desafio

### Exemplo 1


1. Qual o propósito dessa consulta?

   Listar usuários com perfil 'ADMIN' que tiveram mais de 5 logins bem-sucedidos, mostrando o total de logins de cada um em ordem decrescente.


2. Há erros lógicos ou sintáticos?

   Não há erros sintáticos. Logicamente, o uso do LEFT JOIN funciona - ele garante que o usuário apareça mesmo se não tiver logins, mas o HAVING COUNT(a.id) > 5 acaba excluindo esses casos. Talvez usar INNER JOIN seria mais eficiente e direto aqui.

- **3. Que tipo de cenário de teste você derivaria a partir dela?**
    - Valores limites:
        - Positivo: ADMIN com 6 logins (deve aparecer).
        - Negativo: ADMIN com 5 logins (não deve aparecer).
    - Cenário de perfil:
        - Usuário `'USER'` com 6 logins (não deve aparecer).

### Exemplo 2

1. O que há de errado nesta consulta no PostgreSQL? 

   'false'` é string, não booleano no PostgreSQL.


2. Como corrigir?
```sql
SELECT * FROM usuarios WHERE bloqueado = false;
-- ou
SELECT * FROM usuarios WHERE NOT bloqueado;
```
3. Como um teste automatizado poderia detectar essa falha? 

   Validar tipo da coluna (`Schema Validation`) ou conferir resultado da query.

### Exemplo 3

1. Descreva um cenário que resulte em "BLOQUEADO";
   
   Um usuário que errou a senha 3 vezes consecutivas, resultando no valor 3 na coluna u.tentativas


2. Como validar a consistência após o teste;


3. Como limpar a base após o teste?

   Pode ser feito com um 
```sql
UPDATE usuarios SET tentativas = 0 WHERE username = 'usuario_teste';
```
por exemplo. Ou utilizar transactions e rollback ao final do teste, caso sejam alterados diversos usuários.

### Exemplo 4

1. Qual o erro na sintaxe?

   O (+) não é um comando do PostgreSQL, é usado no Oracle para outer joins.


2. Como reescrever corretamente?

   Pode ser usado um LEFT JOIN que possui uma função semelhante:
```sql
SELECT u.username, a.data_evento
FROM usuarios u
LEFT JOIN auditoria_login a ON u.id = a.usuario_id;
```
3. Que erro o PostgreSQL retornaria?

   Syntax Error - algo como ERROR: syntax error at or near "(+)".

### Exemplo 5

1. Qual o propósito da consulta?

   É o que chamamos de identificar "dados órfãos". A query busca registros na tabela de auditoria que referenciam um usuario_id que não existe mais (ou nunca existiu) na tabela de usuários.


2. Como ela contribui para testes de integração?

   Validar a integridade dos dados em uma exclusão (um DELETE, por exemplo), verificando se estão apagando as dependências ou se a integridade referencial está ativa.


3. Que cenário de teste validaria isso?
   - Teste de exclusão de usuário: após deletar usuário, verificar se há auditoria órfã
   - Teste de rollback: garantir que transações mantenham consistência
   - Teste de migração: validar dados após script de atualização


4. Como evitar o problema no banco?

   Usando chaves estrangeiras com a restrição *ON DELETE CASCADE* ou *ON DELETE RESTRICT* na definição da tabela auditoria_login. Ou, no momento da exclusão, usar *CASCADE*.

