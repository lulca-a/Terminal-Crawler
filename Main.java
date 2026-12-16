
import personagem.Personagem;
import personagem.classe.Guerreiro;
import personagem.raca.Humano;

public class Main {
    public static void main() {
        Personagem war = new Personagem("Astolfo", new Humano(), new Guerreiro());
        System.out.println(war);
        war.Mochilha();
        war.equipar(0);
        war.Mochilha();
        war.equipar(1);
        war.Mochilha();

    }
}