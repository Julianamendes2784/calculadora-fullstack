# Calculadora

Projeto de calculadora desenvolvido em duas versões: **Java (terminal)** e **Web (HTML + CSS + JS)**.

## Funcionalidades

- ➕ Adição
- ➖ Subtração
- ✖️ Multiplicação
- ➗ Divisão (com proteção contra divisão por zero)
- %  Porcentagem
- Suporte a números decimais
- Encadeamento de operações

---

## Versão Java (terminal)

### Pré-requisitos
- Java JDK 8 ou superior instalado

### Como executar

```bash
# Compilar
javac src/Calculadora.java -d out

# Executar
java -cp out Calculadora
```

### Exemplo de uso

```
╔══════════════════════════╗
║       CALCULADORA        ║
╚══════════════════════════╝

Operações disponíveis:
  1 → Adição       (+)
  2 → Subtração    (-)
  3 → Multiplicação(×)
  4 → Divisão      (÷)
  5 → Porcentagem  (%)
  0 → Sair

Escolha uma operação: 1
Digite o primeiro número: 150
Digite o segundo número: 75

Operação: 150.00 + 75.00
──────────────────────────
Resultado: 225
──────────────────────────
```

---

## Versão Web

### Como usar

Abra o arquivo `index.html` diretamente no navegador — nenhuma instalação necessária.

### Funcionalidades extras da versão web

- Suporte a **teclado físico** (dígitos, operadores, Enter, Backspace, Escape)
- Exibe a expressão atual no display enquanto você digita
- Encadeamento de operações (ex: 5 + 3 × 2)

---

## Estrutura do projeto

```
calculadora/
├── index.html        # Versão web (HTML + CSS + JS)
├── src/
│   └── Calculadora.java  # Versão Java (terminal)
└── README.md
```

---

## Tecnologias

| Versão | Tecnologias |
|--------|------------|
| Java   | Java SE, Scanner |
| Web    | HTML5, CSS3, JavaScript (ES6) |

---

*Projeto desenvolvido para aprendizado de lógica de programação.*