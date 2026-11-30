package Project;
import Project.cells.Cell;
import Project.cells.JumpCell;
import Project.cells.NormalCell;
import Project.cells.QuestionCell;
import java.util.Scanner;

// De momento este main serve para os testes, mais tarde passará a funcionar totalmente.
public class Main {
    public static void main(String[] args){
       /* Player p = new Player("JJ");
        p.mostrarInfo();
        p.move(5);
        p.move(-10);
        p.setPosicao(9);
        p.mostrarInfo();*/

        /*Dice dado = new Dice();
        for(int i=0; i<10; i++){
            System.out.print(dado.lancar() + " ");
        }*/
        /*
        Player ana = new Player("Ana");
        ana.setPosicao(0);
        Cell avanco = new JumpCell(9);
        System.out.println(avanco.aterrar(ana));
        Cell recuo = new JumpCell(7);
        System.out.println(recuo.aterrar(ana));
        Cell normal = new NormalCell(4);
        System.out.println(normal.aterrar(ana));*/
        /*
        Scanner scanner = new Scanner(System.in);
        Cell geral = new QuestionCell(BancoPerguntas.gerais(), scanner);
        Cell mat = new QuestionCell(BancoPerguntas.matematica(), scanner);
        Player ana = new Player("Ana");
        ana.setPosicao(4);
        System.out.println(geral.aterrar(ana));
        System.out.println(mat.aterrar(ana));*/
        /*Scanner sc = new Scanner(System.in);
        Board tabuleiro = new Board(sc);
        Player ana = new Player("Ana");
        ana.setPosicao(5);
        System.out.println(tabuleiro.getCasa(5).aterrar(ana));   // avança da casa 5 para a casa 9
        System.out.println(ana);
        ana.setPosicao(10);
        System.out.println(tabuleiro.getCasa(10).aterrar(ana));  // recua da casa 10 para a casa 7
        ana.setPosicao(4);
        System.out.println(tabuleiro.getCasa(4).aterrar(ana));   // pergunta geral
        ana.setPosicao(2);
        System.out.println(tabuleiro.getCasa(2).aterrar(ana));   // casa normal*/

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do jogador 1: ");
        String nome1 = sc.nextLine();
        System.out.print("Nome do jogador 2: ");
        String nome2 = sc.nextLine();

        Board tabuleiro = new Board(sc);
        Game jogo = new Game(new Player(nome1), new Player(nome2), tabuleiro, sc);

        System.out.println("=== Jogo da Gloria: Desafio do Conhecimento ===");
        jogo.jogar();

        sc.close();
    }

}
