# Exercícios de Tratamento de Exceções em Java

## Exercício 1 - Divisão com Tratamento de Exceções

**Objetivo**: Tratar exceções em operações de divisão.

**Conceitos**:
- `ArithmeticException`: Lançada em operações matemáticas inválidas (divisão por zero)
- `InputMismatchException`: Lançada quando entrada não corresponde ao tipo esperado
- `finally`: Bloco sempre executado, independente de exceções

**Execução**: `java Exercicio1`

## Exercício 2 - IOException em Operações de Arquivo

**Objetivo**: Demonstrar exceções verificadas (checked exceptions).

**Conceitos**:
- `IOException`: Exceção verificada para operações de I/O
- `throws`: Declara que método pode lançar exceção
- Tratamento obrigatório de exceções verificadas

**Execução**: `java Exercicio2`

## Exercício 3 - Exceção Customizada

**Objetivo**: Criar e usar exceções personalizadas.

**Conceitos**:
- Herança de `Exception` para criar exceções customizadas
- `throw`: Lança exceção manualmente
- Validação de regras de negócio com exceções

**Arquivos**: `SaldoInsuficienteException.java`, `Conta.java`
**Execução**: `java Conta`

## Exercício 4 - StackOverflowError

**Objetivo**: Demonstrar erro de pilha e sua correção.

**Conceitos**:
- `StackOverflowError`: Erro quando pilha de chamadas esgota
- Recursão infinita vs recursão com condição de parada
- Diferença entre Error e Exception

**Execução**: `java Exercicio4`

## Exercício 5 - Questões Teóricas

**Respostas sobre**:
1. **Error vs Exception**: Error = problemas graves do sistema; Exception = condições tratáveis
2. **Exceções verificadas**: Devem ser tratadas em tempo de compilação (IOException, SQLException)
3. **Return no finally**: Sobrescreve returns anteriores, má prática
4. **Capturar Throwable**: Não recomendado, pode mascarar erros críticos

## Compilação

```bash
javac *.java
```

## Estrutura de Arquivos

- `Exercicio1.java` - Divisão com tratamento
- `Exercicio2.java` - IOException
- `Conta.java` - Exceção customizada
- `SaldoInsuficienteException.java` - Exceção personalizada
- `Exercicio4.java` - StackOverflowError
- `Exercicio5_Respostas.txt` - Respostas teóricas