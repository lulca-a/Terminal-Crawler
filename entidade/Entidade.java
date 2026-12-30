package entidade;
import sistemas.Atributos;
import sistemas.Item;
import java.util.Random;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Entidade {

    private String nome;
    private int vida;
    private int dano;
    private int armadura;
    private boolean agressivo;
    private Map<String, String> falas = new HashMap<>();
    private ArrayList<Item> dropList;

    public Entidade(String nome, int vida, int dano, int armadura, boolean agressivo,Item... drops) {
        this.nome = nome;
        this.vida = vida;
        this.dano = dano;
        this.armadura = armadura;
        this.agressivo = agressivo;
        if (drops == null){
            this.dropList = new ArrayList<>();
        }else{
            this.dropList = new ArrayList<>(Arrays.asList(drops));
        }
    }
    public Entidade(Entidade e){
        this.nome = e.getNome();
        this.vida = e.getVida();
        this.dano = e.getDano();
        this.armadura = e.getArmadura();
        this.agressivo = e.getAgressivo();
        this.dropList = e.getDropList();
    }
    @Override
    public String toString(){
        return ("Este é " + this.nome);  
    }
    public void addDrop(Item i){
        this.dropList.add(i);
    }

    public void addFalas(String titulo, String frase) {
        this.falas.put(titulo, frase);
    }

    public void getFalas(String titulo) {
        this.falas.get(titulo);
    }
    public boolean getAgressivo(){
        return this.agressivo;
    }
    public int getArmadura() {
        return this.armadura;
    }

    public int getVida() {
        return this.vida;
    }

    public int getDano() {
        return this.dano;
    }
    public ArrayList<Item> getDropList(){
        return this.dropList;
    }
    public String getNome() {
        return this.nome;
    }

    public Item Drop(){
    // No futuro será necessário refinar o dropchance
    if (this.dropList.size() == 0){
        System.out.println("Nada cai de " + this.getNome());
        return null;
    }
    Random random = new Random();
    Item i = this.dropList.get(random.nextInt(dropList.size()));
    System.out.println("O item " + i.getNome() + " caiu de " + this.getNome());
    return i;
        
    }
}