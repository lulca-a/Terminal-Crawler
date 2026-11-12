package personagem.classe;

public class Guerreiro extends Classe{
    private String nome;
    private int vida;
    private int armadura;
    private int nivel;
    private int forca;
    private int destreza;
    private int inteligencia;

    public Guerreiro(){
        super("Guerreiro",12,13,
            3,2,0);
        this.nome ="Guerreiro";
        this.vida = 12;
        this.armadura = 13;
        this.nivel = 1;
        this.forca = 3;
        this.destreza = 2;
        this.inteligencia = 0;
    }

    public void lvlUP(){

    }
}