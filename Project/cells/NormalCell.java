package Project.cells;
import Project.Player;

public class NormalCell extends Cell {

    @Override
    public String aterrar(Player jogador){
       return jogador.getNome() + " está numa casa Normal: ";
    }

}
