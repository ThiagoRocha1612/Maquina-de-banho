# Máquina de Banho Pet 🧼🐶

Sistema em Java executado via terminal (CLI) que simula o funcionamento de uma máquina automatizada de banho para animais de estimação, gerenciando suprimentos (água e shampoo), o estado de higiene do pet e a manutenção do equipamento.

---

## 📌 Funcionalidades

* **Gerenciamento do Pet:**
* Inserção de um PET na máquina informando o nome.
* Verificação se há algum PET no equipamento.
* Execução do processo de banho no PET.
* Remoção do PET limpo.


* **Controle de Suprimentos:**
* Abastecimento gradual de água (capacidade máxima de 30L).
* Abastecimento gradual de shampoo (capacidade máxima de 10L).
* Consulta do nível atual de água e shampoo.


* **Manutenção do Equipamento:**
* Execução do ciclo de limpeza/higienização da máquina para reutilização.



---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (Java SE)
* **Entrada/Saída:** `java.util.Scanner` via Terminal

---

## 🏗️ Estrutura do Projeto

```text
.
├── Main.java         # Ponto de entrada do programa e interface CLI (menu interativo)
├── petMachine.java   # Regras de negócio e estado da máquina de banho
└── pet.java          # Modelo que representa o animal de estimação (nome e estado de limpeza)

```

---

## 🚀 Como Executar

### Pré-requisitos

* **JDK (Java Development Kit)** instalado (versão 11 ou superior recomendada).

### Passos

1. **Clonar ou baixar os arquivos** em um mesmo diretório.
2. **Compilar os arquivos Java:**
```bash
javac Main.java petMachine.java pet.java

```


3. **Executar a aplicação:**
```bash
java Main

```



---

## 📋 Exemplo de Menu do Terminal

```text
===Escolha uma das opções.===
1- Dar banho em PET.
2- Abastecer máquina com água.
3- Abastecer a máquina com shampoo.
4- Verificar a água da máquina.
5- Verificar o shampoo da máquina.
6- Verificar se há pet banhando.
7- Colocar PET na máquina.
8- Retirar PET da máquina.
9- Limpar a máquina.
0- Sair.

```

---
