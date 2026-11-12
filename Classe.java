
public class Classe{
    private String nome;
    private int vida;
    private int armadura; 
    
    public Classe(String nome,int vida,int armadura){
        this.nome = nome;
        this.vida = vida;
        this.armadura = armadura;
    }
    protected String getNome() {
        return nome;
    }
    protected int getArmadura() {
        return armadura;
    }
    protected int getVida() {
        return vida;
    }

    protected void setArmadura(int armadura) {
        this.armadura = armadura;
    }
    protected void setNome(String nome) {
        this.nome = nome;
    }
    protected void setVida(int vida) {
        this.vida = vida;
    }
}