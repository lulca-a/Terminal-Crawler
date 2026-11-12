package personagem.raca;
public class Raca{
    private String nome;
    private String atbBonus;
    
    protected Raca(String nome, String atbBonus){
        this.nome = nome;
        this.atbBonus = atbBonus;
    }
    public String getNome(){
        return nome;
}
    protected String getAtbBonus(){
        return atbBonus;
    }

}