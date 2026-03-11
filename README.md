# Jogo da Velha (Java)

## Checklist
- [x] Criar um `README.md` para explicar o projeto.
- [x] Incluir instrucoes de compilacao e execucao.
- [x] Documentar regras do jogo e estrutura do codigo.

## Visao geral
Este projeto implementa um jogo da velha em Java para dois jogadores no terminal.

- **Player 1** usa `X`
- **Player 2** usa `O`
- O tabuleiro e `3x3`
- As jogadas sao feitas digitando uma posicao de `1` a `9`

## Como funciona
Ao iniciar, o programa mostra um guia de posicoes:

```text
1 | 2 | 3
---------
4 | 5 | 6
---------
7 | 8 | 9
```

Depois disso, os jogadores alternam turnos ate:
- alguem formar 3 simbolos em linha, coluna ou diagonal; ou
- todas as casas serem preenchidas (empate / "deu velha").

## Estrutura principal
Arquivo principal:
- `src/JogoDaVelha.java`

Metodos principais:
- `iniciarTabuleiro()` - limpa o tabuleiro.
- `realizarJogada(char jogadorAtual)` - le e valida a jogada.
- `imprimirTabuleiroComGuia()` - mostra as posicoes numeradas.
- `imprimirTabuleiro()` - mostra o estado atual do jogo.
- `temVencedor(char jogador)` - verifica condicao de vitoria.
- `deuVelha()` - verifica empate.

## Requisitos
- Java JDK 8 ou superior

## Compilar e executar (PowerShell)
No diretorio raiz do projeto (`JogoDaVelha`), execute:

```powershell
javac .\src\JogoDaVelha.java
java -cp .\src JogoDaVelha
```

## Observacoes
- O codigo usa `Scanner` para leitura de entrada no terminal.
- Entradas invalidas e posicoes ocupadas sao tratadas com mensagens ao usuario.
- Se houver classe utilitaria `IO`, ela precisa estar disponivel no mesmo ambiente para compilacao/execucao.

