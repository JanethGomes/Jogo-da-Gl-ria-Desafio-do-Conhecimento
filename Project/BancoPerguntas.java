package Project;
import java.util.ArrayList;
import java.util.List;

public class BancoPerguntas {
//Aqui temso as questões e respostas que serão usadas pelo Question.
    public static List<Question> gerais() {
        //Criamos uma lista para o Question
        List<Question> lista = new ArrayList<>();

        lista.add(new Question("Qual é o maior país do mundo em área territorial?", "Russia"));
        lista.add(new Question("Em que ano terminou a Segunda Guerra Mundial?", "1945"));
        lista.add(new Question("Qual é o elemento químico representado pelo símbolo O?", "Oxigenio"));
        lista.add(new Question("Quantos jogadores tem uma equipa de basquetebol em campo?", "5"));
        lista.add(new Question("Qual é o rio mais longo de África?", "Nilo"));
        lista.add(new Question("Quem escreveu a saga Harry Potter?", "J. K. Rowling"));

        return lista;
    }

    public static List<Question> matematica() {
        List<Question> lista = new ArrayList<>();

        lista.add(new Question("Resolve: 2x + 3 = 11. Quanto vale x?", "4"));
        lista.add(new Question("Resolve: 3x - 5 = 10. Quanto vale x?", "5"));
        lista.add(new Question("Resolve: 4x + 2 = 18. Quanto vale x?", "4"));
        lista.add(new Question("Resolve: 5x - 3 = 12. Quanto vale x?", "3"));
        lista.add(new Question("Resolve: 6x + 4 = 22. Quanto vale x?", "3"));

        return lista;
    }
}
