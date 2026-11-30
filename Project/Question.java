package Project;

public class Question {
    private final String pergunta;
    private final String resposta;

    public Question(String pergunta, String resposta){
        this.pergunta = pergunta;
        this.resposta = resposta;
    }

    public String getPergunta(){
        return pergunta;
    }
    //Aqui comparamos a resposta dada a cada pergunta
    public boolean verificar(String tentativa){
        return resposta.equalsIgnoreCase(tentativa);
    }
}
