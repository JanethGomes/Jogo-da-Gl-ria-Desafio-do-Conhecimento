package Project.cells;
import Project.Player;

public class JumpCell extends Cell {
    private final int destino;

    public JumpCell(int destino){
        this.destino = destino;
    }


    @Override
    //A origem do jogador é determinado pela posicao atual do jogador.
    public String aterrar(Player jogador){
        int origem = jogador.getPosicao();
        jogador.setPosicao(destino);

        if (destino>origem){
            return jogador.getNome()+" avança da casa: "+ origem+ " para a casa: "+destino;
        }else {
            return jogador.getNome()+" recua da casa: "+ origem+ " para a casa: "+destino;
        }
    }
}
