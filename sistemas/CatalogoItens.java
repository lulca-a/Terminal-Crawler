package sistemas;

import java.util.HashMap;
import java.util.Map;;
public class CatalogoItens{
    private Map<String,Item> itens = new HashMap<>();

    public CatalogoItens(){
        itens.put("espada_madeira",
            new Item("Espada de madeira","Arma" ,"Uma mão", 1, 0, 0,
            "Espada simples", null));
        
        itens.put("malha_puida",
            new Item("Malha puída", "Armadura","Torso", 0, 2, 0,
            "Espada simples", null));
        
        itens.put("pocao_cura_pequena",
            new Item("Poção de cura pequena","Consumível" ,"Poção", 1, 0, 0,
            "Espada simples", null));
        
        }
    
    public Item getItem(String id){
         Item i = itens.get(id);
         return new Item(i);
    }
}

