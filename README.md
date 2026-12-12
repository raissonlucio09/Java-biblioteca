# Biblioteca em Java

Projeto simples em **Java** pra praticar os pilares da Programação Orientada a Objetos (POO), usando uma biblioteca como exemplo.

Autor: **Raisson Lúcio da Silva**

## Como funciona

- `ItemBiblioteca.java` — classe mãe (abstrata) de tudo que pode ser emprestado. Guarda título, ano e se está emprestado ou não, e tem os métodos `emprestar()` e `devolver()`.
- `Livro.java` — herda de `ItemBiblioteca`, tem autor e prazo de empréstimo de **14 dias**.
- `Revista.java` — também herda de `ItemBiblioteca`, tem edição e prazo de empréstimo de **7 dias**.
- `App.java` — programa principal. Cria um livro e uma revista, mostra o catálogo, empresta e devolve cada um.

Os pilares da POO no projeto:

- **Abstração** — a classe `ItemBiblioteca` define o que todo item tem em comum.
- **Encapsulamento** — os atributos são privados e só mudam pelos métodos.
- **Herança** — `Livro` e `Revista` herdam de `ItemBiblioteca`.
- **Polimorfismo** — o `App` trata livro e revista do mesmo jeito, mas cada um mostra sua descrição e seu prazo.

## Como rodar

Precisa do Java instalado. Na pasta do projeto, abra o terminal (Prompt de Comando no Windows) e rode:

```
javac *.java
java App
```

## Saída do programa

```
=== Catálogo da biblioteca ===
Livro: Clean Code, de Robert C. Martin (2008)
Prazo de empréstimo: 14 dias
Status após empréstimo: emprestado
Status final: disponível

Revista: Java Magazine, edição 123 (2024)
Prazo de empréstimo: 7 dias
Status após empréstimo: emprestado
Status final: disponível
```
