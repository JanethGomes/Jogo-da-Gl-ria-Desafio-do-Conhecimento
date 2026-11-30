package Project;
import Project.cells.Cell;

import java.util.Scanner;

public class Game {
    //Criamos uma lista de jogadores, buscamos a classe Player, máximo 2 jogadores.
    private final Player[] jogadores = new Player[2];
    private final Board tabuleiro;
    private final Dice dado = new Dice();
    private final Scanner scanner;
    //Construtor do jogo.
    public Game(Player jogador1, Player jogador2, Board tabuleiro, Scanner scanner) {
        this.jogadores[0] = jogador1;
        this.jogadores[1] = jogador2;
        this.tabuleiro = tabuleiro;
        this.scanner = scanner;
    }

    //Aqui criamos o ciclo principal: alterna os jogadores também.
    public void jogar() {
        int atual = 0;
        boolean fim = false;

        while (!fim) {
            fim = jogarTurno(jogadores[atual]);
            atual = 1 - atual;   // 0 passa a 1, e 1 passa a 0
        }
    }

    //Aqui construímos os turno
    private boolean jogarTurno(Player jogador) {
        System.out.println();
        System.out.println("Vez de " + jogador.getNome() + " (casa " + jogador.getPosicao() + ")");
        System.out.print("Prime Enter para lancar o dado...");
        scanner.nextLine();

        int valor = dado.lancar();
        int nova = jogador.getPosicao() + valor;
        System.out.println(jogador.getNome() + " tirou " + valor);

        // Regra do "exatamente 24"
        if (nova > Board.META) {
            System.out.println("Ultrapassou a casa " + Board.META + ". Fica na casa " + jogador.getPosicao() + ".");
            return false;
        }

        jogador.setPosicao(nova);

        // Vitória
        if (nova == Board.META) {
            System.out.println(jogador.getNome() + " chegou a casa " + Board.META + " e venceu o jogo!");
            return true;
        }

        // Aplica o efeito da casa (polimorfismo)
        Cell casa = tabuleiro.getCasa(nova);
        System.out.println(casa.aterrar(jogador));
        System.out.println(jogador.getNome() + " esta agora na casa " + jogador.getPosicao());

        return false;
    }
}