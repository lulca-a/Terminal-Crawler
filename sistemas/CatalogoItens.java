package sistemas;

import java.util.HashMap;
import java.util.Map;;

public class CatalogoItens {
    private static Map<String, Item> itens = new HashMap<>();

    private CatalogoItens() {
        itens.put("espada_madeira",
                new Item("Espada de madeira", "Arma",null,Slots.MAOPRINCIPAL,false, 1, 0, 0,
                        "Espada simples", null));

        itens.put("malha_puida",
                new Item("Malha puída", "Armadura",null, Slots.TORSO,false, 0, 2, 0,
                        "Espada simples", null));

        itens.put("pocao_cura_pequena",
                new Item("Poção de cura pequena", "Consumível",null, null,false, 1, 0, 0,
                        "Espada simples", null));
        itens.put("clava_grande",
                new Item("Clava Grande","Arma",Atributos.FORCA,Slots.MAOPRINCIPAL,true,3,0,0,
                "Uma clava grande","é uma baita clava"));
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
