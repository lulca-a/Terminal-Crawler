import personagem.Personagem;
import personagem.classe.Guerreiro;
import personagem.raca.Humano;

public class Main{
    public static void main(){        
        Personagem war = new Personagem("Astolfo",new Humano(), new Guerreiro());
        war.quemSouEu();
        war.sofrer(10);
        war.sofrer(3);
        war.sofrer(8);

    
    }
}