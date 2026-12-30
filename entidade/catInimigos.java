package entidade;

import java.util.HashMap;
import java.util.Map;

import sistemas.catItens;
import entidade.Entidade;

public class catInimigos {
    private static Map<String, Entidade> inimigos = new HashMap<>();
    public static final catInimigos instancia = new catInimigos();
    
    private  catInimigos(){
        inimigos.put("goblin",
            new Entidade("goblin", 4, 2, 2, true,
            catItens.get("espada_madeira")));
    }

    private static catInimigos getInstance(){
        return instancia;
    }
    public static Entidade get(String id){
        getInstance();
        Entidade i = inimigos.get(id);
        return new Entidade(i);
    }
}
