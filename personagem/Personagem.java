package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;

public class Personagem{
    private String nome;
    private Raca raca;
    private Classe classe;
    public int vida;
    public int armadura;
    public int ataque_basico;

    public Personagem(String nome, Raca Raca){
        this.nome = nome;
        this.raca = Raca;
    }
    public Personagem(String nome, Raca Raca, Classe Classe){
        this.nome = nome;
        this.raca = Raca;
        this.classe = Classe;

    }
    public void quemSouEu(){
        System.out.print("Eu sou " + this.nome);
        System.out.print(" um " + this.classe.getNome());
        System.out.println(" " + this.raca.getNome());
        System.out.println("Possuo " + this.classe.getVida() + " de vida");
        System.out.println("Possuo " + this.classe.getArmadura() + " de armadura");
    }
    public void atacar(Personagem Alvo){
        //classe.atacar(Alvo)    
    }
    
}