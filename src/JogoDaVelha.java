private static final int TAMANHO_TABULEIRO = 3;
private static final char JOGADOR_X = 'X';
private static final char JOGADOR_O = 'O';
private static final char CASA_VAZIA = ' ';

private static final char[][] tabuleiro = new char[TAMANHO_TABULEIRO][TAMANHO_TABULEIRO];
private static final Scanner ENTRADA = new Scanner(System.in);

void main() {
    iniciarTabuleiro();

    IO.println("Jogo da Velha");
    IO.println("Player1 = X | Player2 = O");
    imprimirTabuleiroComGuia();

    int turno = 1;
    while (true) {
        char jogadorAtual = obterJogadorPorTurno(turno);
        realizarJogada(jogadorAtual);
        imprimirTabuleiro();

        if (temVencedor(jogadorAtual)) {
            IO.println("Jogador " + (jogadorAtual == JOGADOR_X ? "1" : "2") + " venceu!");
            break;
        }

        if (deuVelha()) {
            IO.println("Empate (deu velha)!");
            break;
        }

        turno++;
    }
}

private static void iniciarTabuleiro() {
    for (int linha = 0; linha < TAMANHO_TABULEIRO; linha++) {
        for (int coluna = 0; coluna < TAMANHO_TABULEIRO; coluna++) {
            tabuleiro[linha][coluna] = CASA_VAZIA;
        }
    }
}

private static char obterJogadorPorTurno(int turno) {
    return (turno % 2 == 1) ? JOGADOR_X : JOGADOR_O;
}

private static void realizarJogada(char jogadorAtual) {
    while (true) {
        IO.print("Player " + (jogadorAtual == JOGADOR_X ? "1" : "2") + ", escolha a posição (1-9): ");

        if (!ENTRADA.hasNextInt()) {
            IO.println("Entrada inválida. Digite um número de1 a9.");
            ENTRADA.next(); // descarta token inválido continue;
        }

        int posicao = ENTRADA.nextInt();

        if (!posicaoDentroDoIntervalo(posicao)) {
            IO.println("Posição fora do intervalo. Use valores entre 1 e 9.");
            continue;
        }

        int linha = converterPosicaoParaLinha(posicao);
        int coluna = converterPosicaoParaColuna(posicao);

        if (!casaDisponivel(linha, coluna)) {
            IO.println("Posição já ocupada. Tente outra.");
            continue;
        }

        tabuleiro[linha][coluna] = jogadorAtual;
        return;
    }
}

private static boolean posicaoDentroDoIntervalo(int posicao) {
    return posicao >= 1 && posicao <= 9;
}

private static int converterPosicaoParaLinha(int posicao) {
    return (posicao - 1) / TAMANHO_TABULEIRO;
}

private static int converterPosicaoParaColuna(int posicao) {
    return (posicao - 1) % TAMANHO_TABULEIRO;
}

private static boolean casaDisponivel(int linha, int coluna) {
    return tabuleiro[linha][coluna] == CASA_VAZIA;
}

private static void imprimirTabuleiroComGuia() {
    int guia = 1;
    for (int linha = 0; linha < TAMANHO_TABULEIRO; linha++) {
        for (int coluna = 0; coluna < TAMANHO_TABULEIRO; coluna++) {
            IO.print(guia++);
            if (coluna < TAMANHO_TABULEIRO - 1) {
                IO.print(" | ");
            }
        }
        if (linha < TAMANHO_TABULEIRO - 1) {
            IO.print("\n---------\n");
        }
    }
    IO.println("\n");
}

private static void imprimirTabuleiro() {
    for (int linha = 0; linha < TAMANHO_TABULEIRO; linha++) {
        for (int coluna = 0; coluna < TAMANHO_TABULEIRO; coluna++) {
            char valor = tabuleiro[linha][coluna] == CASA_VAZIA ? '-' : tabuleiro[linha][coluna];
            IO.print(valor);
            if (coluna < TAMANHO_TABULEIRO - 1) {
                IO.print(" | ");
            }
        }
        if (linha < TAMANHO_TABULEIRO - 1) {
            IO.print("\n---------\n");
        }
    }
    IO.println();
}

private static boolean temVencedor(char jogador) {
    return venceuLinha(jogador) || venceuColuna(jogador) || venceuDiagonal(jogador);
}

private static boolean venceuLinha(char jogador) {
    for (int linha = 0; linha < TAMANHO_TABULEIRO; linha++) {
        if (tabuleiro[linha][0] == jogador && tabuleiro[linha][1] == jogador && tabuleiro[linha][2] == jogador) {
            return true;
        }
    }
    return false;
}

private static boolean venceuColuna(char jogador) {
    for (int coluna = 0; coluna < TAMANHO_TABULEIRO; coluna++) {
        if (tabuleiro[0][coluna] == jogador && tabuleiro[1][coluna] == jogador && tabuleiro[2][coluna] == jogador) {
            return true;
        }
    }
    return false;
}

private static boolean venceuDiagonal(char jogador) {
    boolean diagonalPrincipal = tabuleiro[0][0] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][2] == jogador;

    boolean diagonalSecundaria = tabuleiro[0][2] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][0] == jogador;

    return diagonalPrincipal || diagonalSecundaria;
}

private static boolean deuVelha() {
    for (int linha = 0; linha < TAMANHO_TABULEIRO; linha++) {
        for (int coluna = 0; coluna < TAMANHO_TABULEIRO; coluna++) {
            if (tabuleiro[linha][coluna] == CASA_VAZIA) {
                return false;
            }
        }
    }
    return true;
}
