package sistemas;

import java.util.HashMap;
import java.util.Map;;

public class CatalogoItens {
    private static Map<String, Item> itens = new HashMap<>();

    private CatalogoItens() {
        itens.put("espada_madeira",
                new Item("Espada de madeira", "Arma",Slots.MAOPRINCIPAL, 1, 0, 0,
                        "Espada simples", null));

        itens.put("malha_puida",
                new Item("Malha puída", "Armadura", Slots.TORSO, 0, 2, 0,
                        "Espada simples", null));

        itens.put("pocao_cura_pequena",
                new Item("Poção de cura pequena", "Consumível", null, 1, 0, 0,
                        "Espada simples", null));

        itens.put("Ocupado",
                new Item(null, null, null, 0, 0, 0, "", null));
    }

    private static final CatalogoItens instancia = new CatalogoItens();

    public static CatalogoItens getInstance() {
        return instancia;
    }

    public static Item getItem(String id) {
        getInstance();
        // tratar a exceçãode não existir no catálogo
        Item i = itens.get(id);
        return new Item(i);
    }
}
