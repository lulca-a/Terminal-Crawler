package personagem.classe;

import java.util.ArrayList;
import java.util.List;
import sistemas.CatalogoItens;
import sistemas.Item;

public class Guerreiro extends Classe{
    private ArrayList<Item> ItensIniciais = new ArrayList<>(
        List.of(CatalogoItens.getItem("espada_madeira"),
        CatalogoItens.getItem("malha_puida"),
        CatalogoItens.getItem("clava_grande")));
    
    public Guerreiro(){
        super("Guerreiro",12,
        3,2,0);
    }
    @Override 
    public  ArrayList<Item> getItensIniciais(){
        return ItensIniciais;
    }
}