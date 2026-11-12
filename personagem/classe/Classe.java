package personagem.classe;

public class Classe{
    private String nome;
    private int vida;
    private int armadura; 
    private int forca;
    private int destreza;
    private int inteligencia;
    
    
    public Classe(String nome,int vida,int armadura,int forca, int destreza, int inteligencia){
        this.nome = nome;
        this.vida = vida;
        this.armadura = armadura;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
    }
    public String getNome() {
        return nome;
    }
    public int getArmadura() {
        return armadura;
    }
    public int getVida() {
        return vida;
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setVida(int vida) {
        this.vida = vida;
    }

}