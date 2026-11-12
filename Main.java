import personagem.Personagem;
import personagem.classe.Guerreiro;
import personagem.raca.Humano;

public class Main{
    public static void main(){        
        Personagem war = new Personagem("Astolgo",new Humano(), new Guerreiro());
        war.quemSouEu();
    
    }
}