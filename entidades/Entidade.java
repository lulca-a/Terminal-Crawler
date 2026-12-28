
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
    private int dano;
    private int armadura;

    private Map<String,String> falas = new HashMap<>();
    private ArrayList<Item> inventario = new ArrayList<>();

    public Entidade(String nome,int vida,int dano, int armadura){
    this.nome =nome;
    this.vida=vida;
    this.dano = dano;
    this.armadura = armadura;
    }

    public void addFalas(String titulo, String frase){
    this.falas.put(titulo,frase);
    }

    public int getArmadura(){
        return this.armadura;
    }
    public int getVida(){
        return this.vida;
    }
    public int getDano(){
        return this.dano;
    }
    public String getNome(){
        return this.nome;
    }
}