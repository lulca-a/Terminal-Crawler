package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;
import sistemas.Item;
import sistemas.Slots;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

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
        for (Slots s : Slots.values()) {
            this.equipamentos.put(s, null);
        }
    }

    public void equipar(int itemIndex) {
        try {
            Item item = this.inventario.get(itemIndex);
            Slots s = item.getSlot();

            if (item.getduasmaos()) {
                if (this.equipamentos.get(s) != null) {
                    this.inventario.remove(itemIndex);

                    Optional.ofNullable(this.equipamentos.get(Slots.MAOPRINCIPAL)).ifPresent(this.inventario::add);
                    Optional.ofNullable(this.equipamentos.get(Slots.MAOSECUNDARIA)).ifPresent(this.inventario::add);

                    this.equipamentos.put(Slots.MAOPRINCIPAL, item);
                    this.equipamentos.put(Slots.MAOSECUNDARIA, null);

                } else {
                    this.equipamentos.put(Slots.MAOPRINCIPAL, item);
                    this.equipamentos.put(Slots.MAOSECUNDARIA, null);
                    this.inventario.remove(itemIndex);
                }
            } else {
                if (this.equipamentos.get(s) != null) {
                    this.inventario.add(this.equipamentos.get(s));
                    this.equipamentos.put(s, item);
                } else {
                    this.inventario.remove(itemIndex);
                    this.equipamentos.put(s, item);
                }
                // Optional.ofNullable(this.equipamentos.get(s)).ifPresent(this.inventario::remove(itemIndex));
            }
        } catch (

        IndexOutOfBoundsException e) {
            System.out.println("Sem item nesse espaço");
        }
    }

    public void mochilha() {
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

    public void saque(Item i) {
        this.inventario.add(i);
    }

    public void descartar(int itemIndex) {
        try {
            // Item i = this.inventario.get(itemIndex);
            // System.out.println("Tem certeza que deseja descartar "+ i.getNome() + " ?");
            this.inventario.remove(itemIndex);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Item inexistente");
        }
    }

    public String toString() {
        return "Eu sou " + this.nome + " um " + this.classe.getNome() + " " + this.raca.getNome() +
                "\n Possuo " + this.vida + " de vida" +
                "\n Possuo " + this.armadura + " de armadura";
    }

    public int getVida() {
        return this.vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getDano() {
        // criar atributo principal da arma, será usada como requisito
        int dano = (this.forca +
                this.equipamentos.get(Slots.MAOPRINCIPAL).getDano() +
                this.equipamentos.get(Slots.MAOSECUNDARIA).getDano());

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