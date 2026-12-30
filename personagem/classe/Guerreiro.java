package personagem.classe;

import java.util.ArrayList;
import java.util.List;
import sistemas.catItens;
import sistemas.Item;

public class Guerreiro extends Classe {
    private ArrayList<Item> ItensIniciais = new ArrayList<>(
            List.of(catItens.get("espada_madeira"),
                    catItens.get("malha_puida")));

    public Guerreiro() {
        super("Guerreiro", 12,
                3, 2, 0);
    }

    @Override
    public ArrayList<Item> getItensIniciais() {
        return ItensIniciais;
    }
}