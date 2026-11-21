package personagem.classe;

import java.util.ArrayList;
import java.util.List;
import sistemas.CatalogoItens;
import sistemas.Item;

public class Guerreiro extends Classe{
    CatalogoItens cat = new CatalogoItens();
    private ArrayList<Item> ItensIniciais = new ArrayList<>(
        List.of(cat.getItem("espada_madeira"),cat.getItem("malha_puida")));
    
    public Guerreiro(){
        super("Guerreiro",12,13,
        3,2,0);
    }
    @Override 
    public  ArrayList<Item> getItensIniciais(){
        return ItensIniciais;
    }
}