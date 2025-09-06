# Bootcamp Simulator – Java

📌 **Autor:** Lucas Dias Bernardes  
📚 **Curso:** Ciências da Computação – UNIP  
📂 **Arquivo principal:** `Main.java`  

---

## 🎯 Objetivo

Este projeto é um **simulador de Bootcamp** desenvolvido em Java.  
O programa cria cursos, mentorias e bootcamps, e permite simular o acompanhamento de alunos (desenvolvedores) inscritos nos conteúdos.  

O objetivo é praticar **POO (Programação Orientada a Objetos)** em Java, trabalhando com herança, polimorfismo e listas de objetos.  

---

## 🛠️ Tecnologias utilizadas

- **Java 8+** → Linguagem principal do projeto.  
- **Orientação a Objetos** → Classes, herança (`Curso` e `Mentoria` herdam de `Conteudo`), encapsulamento.  
- **Pacotes (`packages`)** → Organização do código em módulos (`dominio`).  
- **Coleções (`List`)** → Para armazenar conteúdos de bootcamps e progresso dos devs.  
- **LocalDate** → Para lidar com datas das mentorias.  

---

## 📝 Descrição do Programa

O simulador realiza as seguintes funções:

1. **Criação de Conteúdos**  
   - Cursos (`Curso`) com título, descrição e carga horária.  
   - Mentorias (`Mentoria`) com título, descrição e data.  

2. **Criação de Bootcamp**  
   - Agrupa cursos e mentorias em um bootcamp (`Bootcamp`).  

3. **Criação de Desenvolvedores (Devs)**  
   - Cada dev pode se inscrever em um bootcamp.  
   - É possível acompanhar os conteúdos **inscritos** e **concluídos**.  

4. **Exibição no Console**  
   - Mostra os conteúdos disponíveis para cada dev e os conteúdos concluídos.  

---

## 🚀 Como Executar

1. Certifique-se de ter o **Java JDK** instalado.  
2. Compile o programa:  

## Este projeto é um exemplo prático de POO em Java, mostrando como organizar e manipular objetos, herança e coleções.
## Ele serve como base para construir sistemas maiores de gerenciamento de cursos, bootcamps ou plataformas educacionais.
