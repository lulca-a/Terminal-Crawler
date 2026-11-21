package personagem.classe;

import java.util.ArrayList;

import sistemas.Item;

public class Classe{
    private String nome_classe;
    private int vida_classe;
    private int armadura_classe; 
    private int forca_classe;
    private int destreza_classe;
    private int inteligencia_classe;
    private ArrayList<Item> ItensIniciais = new ArrayList<>();
    
    public Classe(String nome_classe,int vida_classe,int armadura_classe,
        int forca_classe, int destreza_classe, int inteligencia_classe){
        this.nome_classe = nome_classe;
        this.vida_classe = vida_classe;
        this.armadura_classe = armadura_classe;
        this.forca_classe = forca_classe;
        this.destreza_classe = destreza_classe;
        this.inteligencia_classe = inteligencia_classe;
    }
    public String getNome() {
        return nome_classe;
    }
    public int getArmadura() {
        return armadura_classe;
    }
    public int getVida() {
        return vida_classe;
    }
    public ArrayList<Item> getItensIniciais() {
        return ItensIniciais;
    }

    public void setArmadura(int armadura_classe) {
        this.armadura_classe = armadura_classe;
    }
    public void setNome(String nome_classe) {
        this.nome_classe = nome_classe;
    }
    public void setVida(int vida_classe) {
        this.vida_classe = vida_classe;
    }
    public int getDestreza() {
        return destreza_classe;
    }
    public int getForca() {
        return forca_classe;
    }
    public int getInteligencia() {
        return inteligencia_classe;
    }


}