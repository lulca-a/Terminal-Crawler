package personagem;

import personagem.classe.Classe;
import personagem.raca.Raca;

public class Personagem{
    private String nome;
    private Raca raca;
    private Classe classe;
    private  int vida;
    private  int armadura;
    private  int ataque_basico;


    public Personagem(String nome, Raca Raca){
        this.nome = nome;
        this.raca = Raca;
    }
    public Personagem(String nome, Raca Raca, Classe Classe){
        this.nome = nome;
        this.raca = Raca;
        this.classe = Classe;
        this.vida = Classe.getVida();
        this.armadura = Classe.getVida();
    }
    public void quemSouEu(){
        System.out.print("Eu sou " + this.nome);
        System.out.print(" um " + this.classe.getNome());
        System.out.println(" " + this.raca.getNome());
        System.out.println("Possuo " + this.vida + " de vida");
        System.out.println("Possuo " + this.armadura + " de armadura");
    }
    public void atacar(Personagem Alvo){
         //validar se é personagem

    }
    public void sofrer(int dano){
        int armaduraAtual = this.armadura;
        int vidaAtual = this.vida;
        int hit = armaduraAtual - dano;

        if (hit>=0){
            this.armadura = hit;
            System.out.println("block!");
        }else{
            this.vida = (vidaAtual+hit);
            this.armadura=0;
            System.out.println(hit+" de dano recebido");            
        
        }
        System.out.println("vida atual "+this.vida);
        System.out.println("armadura atual "+this.armadura);
    }
    
}