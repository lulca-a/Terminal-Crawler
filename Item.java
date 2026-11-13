public class Item{
    private String nome;
    private String tipo;
    private String subtipo;
    private int dano;
    private int armadura;
    private int cura;
    private String descricao;
    private String historia;

    public Item(String nome,String tipo,String subtipo,int dano,int armadura,int cura,String descricao,String historia){
        this.nome = nome;
        this.tipo = tipo;
        this.subtipo = subtipo;
        this.dano = dano;
        this.armadura = armadura;
        this.descricao = descricao;
        this.historia = historia;
    }
    public int getArmadura() {
        return armadura;
    }
    public int getCura() {
        return cura;
    }
    public int getDano() {
        return dano;
    }
    public String getDescricao() {
        return descricao;
    }
    public String getHistoria() {
        return historia;
    }
    public String getNome() {
        return nome;
    }
    public String[] getTipo() {
        return new String[]{tipo,subtipo};
    }
    
}