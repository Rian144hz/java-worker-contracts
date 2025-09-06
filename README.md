# 📚 Projeto Funcionário & Contratos

Este projeto foi desenvolvido em **Java** com o objetivo de praticar conceitos de **Programação Orientada a Objetos (POO)** e consolidar meu aprendizado no curso.  
A aplicação simula um sistema simples de **gestão de trabalhadores**, onde é possível cadastrar funcionários, associar contratos por hora trabalhada e calcular o salário de um mês específico.

---

## 🚀 Funcionalidades
- Cadastrar **departamento** e **trabalhador** com:
  - Nome
  - Nível do trabalhador (enum: JÚNIOR, PLENO, SÊNIOR)
  - Salário base
- Adicionar múltiplos **contratos de horas** a um trabalhador.
- Calcular a **renda total** do funcionário em um determinado mês/ano, considerando:
  - Salário base
  - Valor dos contratos vinculados ao período

---

## 🧩 Conceitos aplicados
Durante o desenvolvimento deste projeto, pratiquei e aprendi:

- ✅ **Classes e Objetos** em Java  
- ✅ **Associações entre classes** (um `Trabalhador` pertence a um `Departamento` e possui vários `ContratosDeHoras`)  
- ✅ **Enumerações (Enum)** para representar o nível do trabalhador  
- ✅ **Listas (ArrayList)** para armazenar contratos dinamicamente  
- ✅ **Composição** na POO (um trabalhador tem contratos, um contrato tem data/valor/duração)  
- ✅ **Manipulação de datas** com `Date`, `SimpleDateFormat` e `Calendar`  
- ✅ **Encapsulamento** (getters e setters)  
- ✅ **Laços de repetição e estruturas condicionais**  
- ✅ **Boas práticas de organização do código** com `entities`, `enums` e `application`  

---

## 🖼️ Exemplo de uso

### Entrada
Entre com o nome do departamento: DESIGN
Digite os dados do funcionário:
Nome: MATHEUS
Nivel: PLENO
Salario Base: 1200.00
Quantos contratos esse trabalhador tem: 3
Entre com o contrato #1 data:
(DD/MM/YYYY):
20/08/2018
Valor por hora: 50
Duração (horas): 20
Entre com o mês e ano para calcular o salario (MM/YYYY): 08/2018

### Saída
Nome: MATHEUS
Departamento: DESIGN
Salário de 08/2018: 3000.00


---

## 🛠️ Tecnologias utilizadas
- **Java 21**
- **IntelliJ IDEA** (IDE)
- **Git & GitHub** para versionamento

---

## 📖 Aprendizado
Este projeto foi essencial para reforçar minha lógica em **POO**, entender melhor a **composição de classes** e trabalhar com **datas** em Java.  
Também foi uma ótima prática de **organização do código em pacotes** e de como estruturar um pequeno sistema do zero.

> Cada linha escrita aqui representa meu crescimento como futuro **Desenvolvedor Java/Android** 🚀

---

## 🔗 Autor
👤 Matheus Souza  
📧 rianmatheus669@gmail.com  
💻 LinkedIn: [www.linkedin.com/in/matheus-souza7](https://www.linkedin.com/in/matheus-souza7/)

---
✨ *"Aprender programação é um processo contínuo. Este projeto é mais um passo na minha jornada como desenvolvedor."*
