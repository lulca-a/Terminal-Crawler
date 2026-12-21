package entidades;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import sistemas.Atributos;
import sistemas.Item;

import java.util.HashMap;

public abstract class Entidade {
    
    private String nome;
    private int vida;
    private Map<String,String> falas = new HashMap<>();
    private ArrayList<Item> inventario = new ArrayList<>();
    private Map<Atributos,Integer> Atributos = new HashMap<>();

    public Entidade(String nome, int vida){
    // personagem
    }
    public Entidade(String nome){
    // Inimigo
    }
    public Entidade(){
    // npc
    }
}

// Entidade deverá ser herdada de NPC, Inimigos e Personagem