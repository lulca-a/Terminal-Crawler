package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;
import sistemas.Item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Personagem{
    private String nome;
    private Raca raca;
    private Classe classe;
    private int vida;
    private int armadura;
    private int forca;
    private int destreza;
    private int inteligencia;
    private ArrayList<Item> inventario = new ArrayList<>();
    private int inventarioTamanho;
    private enum Slot{
        CABECA,
        TORSO,
        PERNAS,
        COLAR,
        ANEL,
        MAODIREITA,
        MAOESQUERDA
    }
    private Map<Slot,Item> equipamentos = new HashMap<>();
    
    public Personagem(String nome, Raca Raca, Classe Classe){
        this.nome = nome;
        this.raca = Raca;
        this.classe = Classe;
        this.vida = Classe.getVida();
        this.armadura = Classe.getArmadura();
        this.forca = Classe.getForca();
        this.destreza = Classe.getDestreza();
        this.inteligencia = Classe.getInteligencia();
        this.inventario.addAll(Classe.getItensIniciais());
        this.equipamentos.put(Slot.CABECA, null);
        this.equipamentos.put(Slot.TORSO, null);
        this.equipamentos.put(Slot.PERNAS, null);
        this.equipamentos.put(Slot.COLAR, null);
        this.equipamentos.put(Slot.ANEL, null);
        this.equipamentos.put(Slot.MAODIREITA, null);
        this.equipamentos.put(Slot.MAOESQUERDA, null);
    }
    public void quemSouEu(){
        System.out.print("Eu sou " + this.nome);
        System.out.print(" um " + this.classe.getNome());
        System.out.println(" " + this.raca.getNome());
        System.out.println("Possuo " + this.vida + " de vida");
        System.out.println("Possuo " + this.armadura + " de armadura");
        System.out.println("Meus itens são:");
        for (Item item : this.inventario) {
            System.out.println(item.getNome());
        }
    }
    public void equipar(Item item,Slot Slot){
        String tipo = item.getTipo()[0];
        if (!this.inventario.contains(item)){
            System.out.println("Item não está no inventário");
            return;
        }
        this.equipamentos.put(Slot, item);
        //se tipo condiz com slot, se slot está vazio 
        
    }
    
    
}