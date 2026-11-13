package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;

public class Personagem{
    private String nome;
    private Raca raca;
    private Classe classe;
    private int vida;
    private int armadura;
    private int forca;
    private int destreza;
    private int inteligencia;

    public Personagem(String nome, Raca Raca){
        this.nome = nome;
        this.raca = Raca;
    }
    public Personagem(String nome, Raca Raca, Classe Classe){
        this.nome = nome;
        this.raca = Raca;
        this.classe = Classe;
        this.vida = Classe.getVida();
        this.armadura = Classe.getArmadura();
        this.forca = Classe.getForca();
        this.destreza = Classe.getDestreza();
        this.inteligencia = Classe.getInteligencia();
    }
    public void quemSouEu(){
        System.out.print("Eu sou " + this.nome);
        System.out.print(" um " + this.classe.getNome());
        System.out.println(" " + this.raca.getNome());
        System.out.println("Possuo " + this.vida + " de vida");
        System.out.println("Possuo " + this.armadura + " de armadura");
    }
    
    
}