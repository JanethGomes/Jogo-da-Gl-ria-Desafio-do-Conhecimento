package Project;

import Project.cells.Cell;
import Project.cells.JumpCell;
import Project.cells.NormalCell;
import Project.cells.QuestionCell;

import java.util.Scanner;

public class Board {
    //Estatico, pois é comum a todos, se alguém chegar acaba o jogar.
    public static final int META = 24;
    //Aqui criamos uma lista com a Classe cell
    private final Cell[] casas = new Cell[META + 1];

    public Board(Scanner scanner) {
        //Todas as casas começam como normais
        for (int i = 0; i <= META; i++) {
            casas[i] = new NormalCell();
        }

        //Casas de pergunta (uma de cada categoria, partilhada pelas casas certas)
        Cell geral = new QuestionCell(BancoPerguntas.gerais(), scanner);
        Cell matematica = new QuestionCell(BancoPerguntas.matematica(), scanner);

        casas[4] = geral;
        casas[11] = geral;
        casas[15] = geral;
        casas[20] = geral;

        casas[8] = matematica;
        casas[17] = matematica;

        //Casas de avanço
        casas[5] = new JumpCell(9);
        casas[12] = new JumpCell(16);

        //Casas de recuo
        casas[10] = new JumpCell(7);
        casas[19] = new JumpCell(14);
    }

    public Cell getCasa(int posicao) {
        return casas[posicao];
    }
}
