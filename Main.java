import entidade.*;
import personagem.Personagem;
import personagem.classe.Guerreiro;
import personagem.raca.Humano;
import sistemas.CatalogoItens;
import sistemas.Item;

public class Main {
    public static void main() {
        Personagem war = new Personagem("Astolfo", new Humano(), new Guerreiro());
        System.out.println(war);
        war.mochilha();
        Entidade fazendeiro = new Entidade(
            "Johnatan", 5, 1, 1,false);
        System.out.println(fazendeiro);
        fazendeiro.Drop();
    }
}