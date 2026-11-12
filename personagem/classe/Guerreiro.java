package personagem.classe;

public class Guerreiro extends Classe{
    private String nome;
    private int vida;
    private int armadura;
    private int nivel;
    

    public Guerreiro(){
        super("Guerreiro",12,13);
        this.nome ="Guerreiro";
        this.vida = 12;
        this.armadura = 13;
        this.nivel = 1;
    }
    public void lvlUP(){

    }
}