package sistemas;
import personagem.Personagem;

public class Combate {
    public static void atacar(Personagem atacante,Personagem defensor){
        // validação de existencia de personagens
            if (atacante == null && defensor == null){
                System.out.println("Personagem inexistente");
                return;
            }
        // validação se personagens estão vivos
            if (atacante.getVida()<=0){
                return;
            }
        // get dano
            int dano_bruto = atacante.Dano();
        // get armor
            int armor = defensor.getArmadura();
            int vida = defensor.getVida();
        // calcular dano
            if (armor>=dano_bruto){
                defensor.setArmadura(armor-dano_bruto);
            }else{
                defensor.setVida(dano_bruto-armor);
            }
        // get vida
        //aplicar dano
        //aplicar consequencias (morte)
        // aplicar efeitos (stun, veneno, sangramento)
        
    }
    public static void efeitos(){
        //
    }
}