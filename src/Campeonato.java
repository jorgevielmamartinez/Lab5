import java.util.ArrayList;

public class Campeonato{
    public static void main(String[] args) {
        ArrayList<CocheDeCarreras> s = new ArrayList<>();
        CocheDeCarreras p = new PrototipoLM("Ab", "b3", 68, true);
        s.add(p);
        CocheDeCarreras p2 = new PrototipoLM("Ac", "m7", 80, false);
        s.add(p2);
        CocheDeCarreras g = new GranTurismo("Ft", "p9", 76, 144);
        s.add(g);
        CocheDeCarreras g2 = new GranTurismo("Rd", "g4", 60, 93);
        s.add(g2);
        for(CocheDeCarreras m:s){
            if(m instanceof GranTurismo){
                System.out.println("Es de tipo gran turismo");
                System.out.println(m.mostrarDatos());
                m.competir();
            } else if (m instanceof PrototipoLM) {
                System.out.println("Es de tipo PrototipoLm");
                System.out.println(m.mostrarDatos());
                m.competir();
            }
        }
    }
}
