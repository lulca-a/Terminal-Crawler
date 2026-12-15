package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;
import sistemas.CatalogoItens;
import sistemas.Item;
import sistemas.Slots;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Personagem {
    private String nome;
    private Raca raca;
    private Classe classe;
    private int vida;
    private int armadura;
    private int forca;
    private int destreza;
    private int inteligencia;
    private ArrayList<Item> inventario = new ArrayList<>();

    private Map<Slots, Item> equipamentos = new HashMap<>();

    public Personagem(String nome, Raca Raca, Classe Classe) {
        this.nome = nome;
        this.raca = Raca;
        this.classe = Classe;
        this.vida = Classe.getVida();
        // this.armadura
        this.forca = Classe.getForca();
        this.destreza = Classe.getDestreza();
        this.inteligencia = Classe.getInteligencia();
        this.inventario.addAll(Classe.getItensIniciais());
        this.equipamentos.put(Slots.CABECA, null);
        this.equipamentos.put(Slots.TORSO, null);
        this.equipamentos.put(Slots.PERNAS, null);
        this.equipamentos.put(Slots.COLAR, null);
        this.equipamentos.put(Slots.ANEL, null);
        this.equipamentos.put(Slots.MAOPRINCIPAL, null);
        this.equipamentos.put(Slots.MAOSECUNDARIA, null);
    }

    public void quemSouEu() {

    }

    public void equipar(int itemIndex) {
        try {
            Item item = this.inventario.get(itemIndex);
            Slots s = item.getSlot();
            if (this.equipamentos.get(s) != null) {//caso haja um equipamento no slot
                if (s == Slots.DUASMAOS){

                }else{
                this.inventario.add(this.equipamentos.get(s));
                this.equipamentos.put(s, item);
                }
            } else {//caso de slot vazio
                this.equipamentos.put(s, item);
                this.inventario.remove(itemIndex);
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Sem item nesse espaço");
        }
    }

    public String toString() {
        return "Eu sou " + this.nome + " um " + this.classe.getNome() + " " + this.raca.getNome() +
                "\n Possuo " + this.vida + " de vida" +
                "\n Possuo " + this.armadura + " de armadura";
    }

    public Item getInventarioItem(int i) {
        return this.inventario.get(i);
        // validar o erro de out of index
    }

    public void Mochilha() {
        System.out.println("Meus itens são:");
        try {
            for (int i = 0; i < this.inventario.size(); i++) {
                System.out.println(i + ". " + this.inventario.get(i).getNome());
            }
            for (Slots s : this.equipamentos.keySet()) {
                if (this.equipamentos.get(s) != null) {
                    System.out.println(this.equipamentos.get(s).getNome() + " (" + s + ")");
                }
            }
            System.out.println("=============================================");
        } catch (IndexOutOfBoundsException e) {
            return;
        }
    }

    public int getVida() {
        return this.vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int Dano() {
        int dano = (this.forca +
                this.equipamentos.get(Slots.MAOPRINCIPAL).getDano());

        if (dano < 0) {
            return 0;
        } else {
            return dano;
        }
    }

    public int getArmadura() {
        return this.armadura;
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }
}