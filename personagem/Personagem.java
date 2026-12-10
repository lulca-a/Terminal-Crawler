package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;
import sistemas.CatalogoItens;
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
        // this.armadura
        this.forca = Classe.getForca();
        this.destreza = Classe.getDestreza();
        this.inteligencia = Classe.getInteligencia();
        this.inventarioTamanho = 9;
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
        
    }
    public void equipar(Item item){
        String slot = ite
        m.getTipo()[1];
        
        if (!this.inventario.contains(item)){
            System.out.println("Item não está no inventário");
            return;
        }

        switch (slot) {
            case "Torso":
                this.equipamentos.put(Slot.TORSO, item);
                System.out.println("Item equipado!");
                break;
            case "Cabeça":
                this.equipamentos.put(Slot.CABECA, item);
                System.out.println("Item equipado!");
                break;
            case "Pernas":
                this.equipamentos.put(Slot.PERNAS, item);
                System.out.println("Item equipado!");                
                break;
            case "Colar":
                this.equipamentos.put(Slot.COLAR, item);
                System.out.println("Item equipado!");
                break;
            case "Anel":
                this.equipamentos.put(Slot.ANEL, item);
                System.out.println("Item equipado!");
                break;
            case "Uma mão":
                if (this.equipamentos.get(Slot.MAODIREITA) == null){
                    this.equipamentos.put(Slot.MAODIREITA, item);
                    System.out.println("Item equipado!");
                    break;
                }else if (this.equipamentos.get(Slot.MAOESQUERDA) == null){
                    this.equipamentos.put(Slot.MAOESQUERDA, item);
                    System.out.println("Item equipado!");
                    break;
                }
            case "Duas mãos":
                if (this.equipamentos.get(Slot.MAODIREITA) == null && this.equipamentos.get(Slot.MAOESQUERDA) == null){
                    this.equipamentos.put(Slot.MAODIREITA, item);
                    this.equipamentos.put(Slot.MAOESQUERDA, CatalogoItens.getItem("Ocupado"));
                    break;
                }
            default:
                break;
        }

        //se tipo condiz com slot, se slot está vazio 
        
    }
    public String toString(){
        return  "Eu sou " + this.nome +" um " + this.classe.getNome() + " " + this.raca.getNome() +
        "\n Possuo " + this.vida + " de vida" +
        "\n Possuo " + this.armadura + " de armadura"; 
    }
    
    public Item getInventarioItem(int i){
        return this.inventario.get(i);
        //validar o erro de out of index
    }
    public void Mochilha(){
        System.out.println("Meus itens são:");
        for (int i = 0; i <= inventarioTamanho; i++) {
            
            System.out.println(i+". "+this.inventario.get(i).getNome());
            //fazer o try para pegar o out of range, e printar só o número
        }
    }
    public int getVida() {
        return this.vida;
    }
    public void setVida(int vida){
        this.vida = vida;
    }
    public int Dano(){
        int dano = (this.forca + 
                this.equipamentos.get(Slot.MAODIREITA).getDano());
        
        if (dano<0){
            return 0;
        }else{
            return dano;
        }
    }
    public int getArmadura(){
        return this.armadura;
    }    
    public void setArmadura(int armadura){
     this.armadura = armadura;
    }    
    }