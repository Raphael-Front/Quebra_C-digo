# Quebra-Código

> 🇧🇷 Português | [🇺🇸 English below](#-quebra-código-1)

---

## 🇧🇷 Quebra Código

Plataforma web acadêmica com uma coleção de minijogos interativos, desenvolvida como projeto escolar para praticar lógica, programação web e integração entre front-end e back-end.

### Jogos disponíveis

| Jogo | Descrição |
|------|-----------|
| 💣 Campo Minado | Clássico Minesweeper com dificuldades ajustáveis |
| 🔢 Sudoku | Puzzle numérico 9x9 |
| 🧠 Memória | Jogo de pares de cartas |
| 🔗 Connect 4 | Conecte 4 peças na vertical, horizontal ou diagonal |
| 🚦 Semáforo | Jogo de lógica com semáforos |
| ✅ Verdadeiro ou Falso | Quiz de verdadeiro/falso |
| 🥪 Sanduíches | Jogo de montagem de sanduíches |
| 2️⃣ 2048 | Junte números iguais até chegar em 2048 (setas do teclado) |
| 🌊 Flow Free | Conecte pares de cores preenchendo todo o tabuleiro; 10 níveis com dicas (2 por fase, acumuláveis) |
| ⚔️ Aventura RPG | Jogo de aventura em texto |

### Cursos

Além dos jogos, a plataforma oferece **cursos de programação** (HTML, CSS, JavaScript, Python, TypeScript, C++, etc.). Cada curso tem lições em sequência, com navegação pela sidebar: nome do curso no topo, lista de lições e link **Home** no canto inferior esquerdo para voltar à página inicial. A área principal exibe o título da lição em destaque e o conteúdo.

### Tecnologias

- **Back-end:** Java com Spring Boot
- **Front-end:** HTML5, CSS3, JavaScript (Vanilla)
- **Estilização:** CSS com variáveis customizadas e design responsivo
- **Controle de versão:** Git / GitHub
- **Análise de código:** Qodana (JetBrains)

### Como rodar o projeto

#### Pré-requisitos

- [Java 17+](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/) ou usar o wrapper incluso (`mvnw`)
- Git

#### Passo a passo

```bash
# 1. Clone o repositório
git clone https://github.com/seu-usuario/quebra-codigo-integrado.git

# 2. Acesse a pasta do projeto
cd quebra-codigo-integrado

# 3. Execute com Maven
./mvnw spring-boot:run
# ou no Windows:
mvnw.cmd spring-boot:run
```

> Após iniciar, acesse **http://localhost:8150** no navegador.

#### Build para produção

```bash
./mvnw clean package
java -jar target/*.jar
```

### Estrutura do projeto

```
src/
└── main/
    ├── java/               # Código back-end (Spring Boot)
    └── resources/
        └── static/
            ├── index.html  # Página inicial
            ├── css/        # Estilos globais
            ├── courses/    # Página de curso (sidebar + lições)
            └── games/      # Jogos individuais
                ├── minesweeper/
                ├── sudoku/
                ├── memory/
                ├── connect4/
                ├── 2048/
                ├── flow-free/
                ├── aventura-rpg/
                └── Zcomming/
```

### Equipe

> Bryan Loyola
> Raphael Martins
> Thiago Vinicius
> Thomaz Arthur
> Victor Hugo

---
---

## 🇺🇸 Quebra-Código

An academic web platform featuring a collection of interactive mini-games, developed as a school project to practice logic, web programming, and front-end/back-end integration.

### Available Games

| Game | Description |
|------|-------------|
| 💣 Minesweeper | Classic Minesweeper with adjustable difficulty |
| 🔢 Sudoku | 9x9 number puzzle |
| 🧠 Memory | Card matching game |
| 🔗 Connect 4 | Connect 4 pieces vertically, horizontally or diagonally |
| 🚦 Traffic Light | Logic game with traffic lights |
| ✅ True or False | True/false quiz |
| 🥪 Sandwiches | Sandwich assembly game |
| 2️⃣ 2048 | Merge equal numbers to reach 2048 (keyboard arrows) |
| 🌊 Flow Free | Connect color pairs by filling the entire board; 10 levels with hints (2 per level, stackable) |
| ⚔️ RPG Adventure | Text-based adventure game |

### Courses

Besides the games, the platform includes **programming courses** (HTML, CSS, JavaScript, Python, TypeScript, C++, etc.). Each course has sequential lessons, with sidebar navigation: course name at the top, lesson list, and **Home** link in the bottom-left corner to return to the main page. The main area shows the lesson title and content.

### Tech Stack

- **Back-end:** Java with Spring Boot
- **Front-end:** HTML5, CSS3, Vanilla JavaScript
- **Styling:** CSS with custom properties and responsive design
- **Version control:** Git / GitHub
- **Code analysis:** Qodana (JetBrains)

### How to Run

#### Prerequisites

- [Java 17+](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/) or use the included wrapper (`mvnw`)
- Git

#### Steps

```bash
# 1. Clone the repository
git clone https://github.com/your-username/quebra-codigo-integrado.git

# 2. Navigate to the project folder
cd quebra-codigo-integrado

# 3. Run with Maven
./mvnw spring-boot:run
# or on Windows:
mvnw.cmd spring-boot:run
```

> Once started, open **http://localhost:8150** in your browser.

#### Production Build

```bash
./mvnw clean package
java -jar target/*.jar
```

### Project Structure

```
src/
└── main/
    ├── java/               # Back-end code (Spring Boot)
    └── resources/
        └── static/
            ├── index.html  # Home page
            ├── css/        # Global styles
            ├── courses/    # Course page (sidebar + lessons)
            └── games/      # Individual games
                ├── minesweeper/
                ├── sudoku/
                ├── memory/
                ├── connect4/
                ├── 2048/
                ├── flow-free/
                ├── aventura-rpg/
                └── Zcomming/
```

### 👥 Team

> Bryan Loyola
> Raphael Martins
> Thiago Vinicius
> Thomaz Arthur
> Victor Hugo
