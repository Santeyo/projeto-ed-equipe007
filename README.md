# Projeto Final ED — Player Multimídia (Tema 7)

Aplicação em Java via console para gerenciamento e reprodução simulada de sessões multimídia híbridas (**vídeos, áudios e imagens**), utilizando implementações próprias de **Lista Duplamente Encadeada**, **Fila Encadeada** e **Pilha Encadeada**.

## Integrantes

- Flávio Santiago Martins Filho — 202606840021
- Gabriela Patrocinio Do Rosario — 202507040033
- Cristiano Renan Silva da Silva — 202606840040
- um nome — matricula
- outro  — mais matricula

## Como compilar, testar e executar

### Testes das Estruturas (`ListaTest`, `FilaTest` e `PilhaTest`)

Na raiz do repositório (`projeto-ed-equipe007`), via terminal (**Windows — Git Bash ou PowerShell**):

```bash
# 1. Compilar o código principal
javac -encoding UTF-8 -d out/main src/main/java/br/ufpa/ed/player/estruturas/*.java

# 2. Compilar os testes automatizados (JUnit 5)
javac -encoding UTF-8 -cp "out/main;lib/junit-platform-console-standalone-1.10.2.jar" -d out/test src/test/java/br/ufpa/ed/player/estruturas/*.java

# 3. Executar todos os testes
java -jar lib/junit-platform-console-standalone-1.10.2.jar execute --class-path "out/main;out/test" --scan-class-path
```

*(Os comandos de execução do sistema principal via `Main.java`, o roteiro de demonstração e a seção **Uso de IA** serão adicionados na entrega final).*
