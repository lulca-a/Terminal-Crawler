package sistemas;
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
    //criação normal do item para ser inserido no Map do CatálogoItens    
        this.nome = nome;
        this.tipo = tipo;
        this.subtipo = subtipo;
        this.dano = dano;
        this.armadura = armadura;
        this.descricao = descricao;
        this.historia = historia;
    }
    public Item(Item i){
    //cópia da instancia de um item para que ele seja unico qunado na mão do jogador
        this.nome = i.getNome();
        this.tipo = i.getTipo()[0];
        this.subtipo = i.getTipo()[1];
        this.dano = i.getDano();
        this.armadura =i.getArmadura();
        this.descricao = i.getDescricao();
        this.historia = i.getHistoria();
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