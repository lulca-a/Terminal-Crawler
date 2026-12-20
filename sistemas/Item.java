package sistemas;
public class Item{
    private String nome;
    private String tipo;
    private Slots slot;
    private int dano;
    private int armadura;
    private int cura;
    private String descricao;
    private String historia;
    private boolean duasmaos;
    private Atributos atributos;

    public Item(String nome,String tipo,Atributos atb,Slots slot,boolean duasmaos,int dano,int armadura,int cura,String descricao,String historia){
    //criação normal do item para ser inserido no Map do CatálogoItens
        this.nome = nome;
        this.tipo = tipo;
        this.slot = slot;
        this.dano = dano;
        this.armadura = armadura;
        this.descricao = descricao;
        this.historia = historia;
        this.duasmaos = duasmaos;
        this.atributos = atb;
    }
    public Item(Item i){
    //cópia da instancia de um item para que ele seja unico qunado na mão do jogador
        this.nome = i.getNome();
        this.tipo = i.getTipo();
        this.slot = i.getSlot();
        this.dano = i.getDano();
        this.armadura =i.getArmadura();
        this.descricao = i.getDescricao();
        this.historia = i.getHistoria();
        this.duasmaos = i.getduasmaos();
    }
    public Atributos getAtributos() {
        return atributos;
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
    public String getTipo() {
        return tipo;
    }
    public Slots getSlot(){
        return slot;
    }
    public boolean getduasmaos(){
        return duasmaos;
    }
}