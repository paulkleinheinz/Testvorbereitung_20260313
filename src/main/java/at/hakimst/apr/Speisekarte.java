package at.hakimst.apr;

import javax.naming.Name;
import java.util.ArrayList;
import java.util.List;

public class Speisekarte {
    private List<Speise> speiseListe;

    public Speisekarte() {
        speiseListe = new ArrayList<>();

    }

        public void speiseHinzufuegen(Speise speise){
            speiseListe.add(speise);
        }

    public String exportCSV(){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("name;preis\n");
        for (Speise s: speiseListe){
            stringBuilder.append(s.getName()+";"+s.getPreis()+"\n");
        }
        return stringBuilder.toString();
    }
}
