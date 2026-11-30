package Project;

public class Player {
    private final String nome;
    private int posicao;
//Criamos o construtor e os getters
    public Player(String nome){
        this.nome = nome;
        this.posicao = 0; //Todo o player começa na casa 0.
    }
    public String getNome(){
        return nome;
    }
    public int getPosicao(){
        return posicao;
    }
    //Para evitar que haja a posibilidade de ao recuar casas, recue até o -1(casa inexistente)
    public void setPosicao(int novaPosicao){
        this.posicao = Math.max(0, novaPosicao);
    }
    //Aqui fazemos o movimento, cuja posição final será entre ao setPosicao que vai controlar o avanço/recuo impedindo que a regra seja desrespeitada.
    public void move(int passo){
        setPosicao(posicao + passo);
    }
    //O que mostar do Player
    public void mostrarInfo(){
        System.out.println(getNome() + " casa: " + getPosicao());
    }


}
