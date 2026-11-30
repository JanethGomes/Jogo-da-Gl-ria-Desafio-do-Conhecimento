package Project;
import java.util.Random;
public class Dice {
    private final Random random = new Random();
    //Para garantir que o dado nunca caia no 0, adicionamos 1 a cada resultado.
    public int lancar(){
        return random.nextInt(6) +1;
    }

}
