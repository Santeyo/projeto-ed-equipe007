# Projeto Final de Estruturas de Dados — Player Multimídia Híbrido (Tema 7)

Aplicação desenvolvida em Java via console que simula a reprodução e o gerenciamento de sessões multimídia híbridas (**vídeos, áudios e imagens**), utilizando implementações próprias e genéricas de **Lista Duplamente Encadeada**, **Fila Encadeada** e **Pilha Encadeada**.

---

## Integrantes da Equipe

- **Flávio Santiago Martins Filho** — Matrícula: `202606840021`
- **Cristiano Renan Silva da Silva** — Matrícula: `202606840040`
- **José Eduardo Monteiro Vanzeler** — Matrícula: `202506840060`
- **Richardson Batista Borges** — Matrícula: `202407040034`

---

## Pré-requisitos

- **Java Development Kit (JDK) 17** ou superior instalado e configurado no `PATH`.
- Nenhuma dependência externa precisa ser instalada: o motor de testes **JUnit 5** (`junit-platform-console-standalone-1.10.2.jar`) já está incluído na pasta `lib/`.

---

## Como Compilar, Testar e Executar

Abra o terminal na pasta raiz do projeto (`projeto-ed-equipe007`) e execute os comandos abaixo:

### Windows (CMD, PowerShell ou Git Bash)

1. **Compilar o código-fonte principal:**
   ```bash
   javac -encoding UTF-8 -d out/main src/main/java/br/ufpa/ed/player/app/*.java src/main/java/br/ufpa/ed/player/estruturas/*.java src/main/java/br/ufpa/ed/player/modelo/*.java src/main/java/br/ufpa/ed/player/servico/*.java
   ```

2. **Compilar e executar a bateria completa de testes (18 testes JUnit 5):**
   ```bash
   javac -encoding UTF-8 -cp "out/main;lib/junit-platform-console-standalone-1.10.2.jar" -d out/test src/test/java/br/ufpa/ed/player/estruturas/*.java src/test/java/br/ufpa/ed/player/servico/*.java
   java -jar lib/junit-platform-console-standalone-1.10.2.jar execute --class-path "out/main;out/test" --scan-class-path
   ```

3. **Executar o Player Multimídia:**
   ```bash
   java -cp out/main br.ufpa.ed.player.app.Main
   ```

---

### Linux / macOS

1. **Compilar o código-fonte principal:**
   ```bash
   javac -encoding UTF-8 -d out/main src/main/java/br/ufpa/ed/player/app/*.java src/main/java/br/ufpa/ed/player/estruturas/*.java src/main/java/br/ufpa/ed/player/modelo/*.java src/main/java/br/ufpa/ed/player/servico/*.java
   ```

2. **Compilar e executar a bateria completa de testes (18 testes JUnit 5):**
   ```bash
   javac -encoding UTF-8 -cp "out/main:lib/junit-platform-console-standalone-1.10.2.jar" -d out/test src/test/java/br/ufpa/ed/player/estruturas/*.java src/test/java/br/ufpa/ed/player/servico/*.java
   java -jar lib/junit-platform-console-standalone-1.10.2.jar execute --class-path "out/main:out/test" --scan-class-path
   ```

3. **Executar o Player Multimídia:**
   ```bash
   java -cp out/main br.ufpa.ed.player.app.Main
   ```

---

## Roteiro Rápido de Uso (Ações Principais)

Ao iniciar a aplicação, o catálogo inicial em `dados/exemplo.csv` (12 mídias entre vídeos, áudios e imagens) é carregado automaticamente na playlist principal (`ListaDuplamenteEncadeada`).

1. **Adicionar mídia à fila "Reproduzir a seguir" (Fila — FIFO):**
   - Digite **`2`** no menu principal, visualize os índices da playlist (``, ``, ``...) e informe o número do item desejado.
   - A mídia entra na `FilaEncadeada` prioritária sem alterar a ordem original da playlist.
2. **Reproduzir próxima mídia (Fila / Lista):**
   - Digite **`1`** no menu principal.
   - O sistema verifica primeiro a `FilaEncadeada`: se houver mídias aguardando, remove a primeira (`dequeue`) e a reproduz. Caso a fila esteja vazia, avança sequencialmente na `ListaDuplamenteEncadeada` (retornando ao início se o modo repetir estiver ligado).
3. **Voltar para a mídia anterior (Pilha — LIFO):**
   - Digite **`3`** no menu principal.
   - O sistema consulta a `PilhaEncadeada` de histórico (`pop`), restaura a última mídia reproduzida e reposiciona o cursor da playlist.

*(O menu também permite listar toda a playlist em \(O(n)\) via iterador na opção **`4`**, inserir novas mídias em qualquer posição na opção **`5`** e alternar o modo repetir na opção **`6`**).*

---

## Uso de IA

Em conformidade com as diretrizes da disciplina, declaramos o uso de ferramentas de Inteligência Artificial (Assistente LLM) exclusivamente como suporte técnico e organizacional nas seguintes etapas:

- **Planejamento e Arquitetura:** Apoio na organização inicial das pastas do repositório, definição das interfaces das estruturas (`Lista`, `Fila`, `Pilha`) e modelagem da hierarquia POO (`Midia` e subclasses).
- **Suporte de Ferramentas:** Orientação nos comandos de configuração do Git/GitHub e execução do JUnit 5 via linha de comando (`javac`/`java`).
- **Revisão e Testes:** Sugestões de casos de borda para os testes unitários (como operações em estruturas vazias, índices fora dos limites e otimização de caminhamento com `Iterator`) e revisão textual da documentação.

Todo o código das estruturas de dados (`ListaDuplamenteEncadeada`, `FilaEncadeada`, `PilhaEncadeada`), regras de negócio e testes foi revisado, compreendido e validado integralmente pelos integrantes da equipe.

