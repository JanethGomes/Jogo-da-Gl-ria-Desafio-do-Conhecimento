package Project.cells;
import Project.Player;
import Project.Question;

import java.util.Random;
import java.util.List;
import java.util.Scanner;

public class QuestionCell extends Cell {
    //Criamos o parâmetro dos objetos da classe Question
    private final List <Question> perguntas;
    private final Random random = new Random();
    private final Scanner scanner;

    public QuestionCell(List<Question> perguntas, Scanner scanner){
        this.perguntas = perguntas;
        this.scanner = scanner;
    }

    @Override
    public String aterrar(Player jogador){
        //na nossa lista perguntas, queremos perguntas aleatorias.
        Question q = perguntas.get(random.nextInt(perguntas.size()));
        //Aqui escrevemos a questão e pedimos a repsosta.
        System.out.println("PERGUNTA: "+ q.getPergunta());
        System.out.println("RESPOSTA: ");
        String tentativa = scanner.nextLine();

        if(q.verificar(tentativa)){
            //Se acertar avança duas casas.
            jogador.move(2);
            return "Correto! " + jogador.getNome() + " avança 2 casas.";
        } else{
            jogador.move(-1);
            return "Errado! " + jogador.getNome() + " recua 1 casa.";
        }
    }

}
