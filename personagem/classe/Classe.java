package personagem.classe;

public class Classe{
    private String nome;
    private int vida;
    private int armadura; 
    
    public Classe(String nome,int vida,int armadura){
        this.nome = nome;
        this.vida = vida;
        this.armadura = armadura;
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