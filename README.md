# Projeto Final ED — Player Multimídia (Tema 7)

## Integrantes

- Flávio Santiago Martins Filho — 202606840021
- Gabriela Patrocinio Do Rosario — 202507040033
- Cristiano Renan Silva da Silva — 202606840040
- e mais um — outra matricula
- uma quinta pessoa - matricula

## Como compilar, testar e executar

*(Colocar aqui os comandos)*

### Testes da Pilha (`PilhaTest`)

Na raiz do repositório (`projeto-ed-equipe007`), via PowerShell:

```powershell
$jars = (Get-ChildItem .\lib -Recurse -Filter *.jar).FullName -join ";"
$sources = (Get-ChildItem .\src\main\java -Recurse -Filter *.java).FullName
$tests = (Get-ChildItem .\src\test\java -Recurse -Filter *.java).FullName

javac -encoding UTF-8 -cp ".\out;$jars" -d .\out $sources$tests
java -cp ".\out;$jars" org.junit.platform.console.ConsoleLauncher execute --select-class br.ufpa.ed.player.estruturas.PilhaTest