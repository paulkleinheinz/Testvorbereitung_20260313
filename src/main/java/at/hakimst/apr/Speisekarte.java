package at.hakimst.apr;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Speisekarte {
    private List<Speise> speiseListe;

    public Speisekarte() {
        speiseListe = new ArrayList<>();

    }

    public void speiseHinzufuegen(Speise speise) {
        speiseListe.add(speise);
    }

    public String exportCSV() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("name;preis\n");
        for (Speise s : speiseListe) {
            stringBuilder.append(s.getName() + ";" + s.getPreis() + "\n");
        }
        return stringBuilder.toString();
    }

    public String exportCSV2() {
        String result = "name;preis\n";
        for (Speise s : speiseListe) {
            result += s.getName() + ";" + s.getPreis() + "\n";
        }
        return result;
    }

    public void writeToFile(File file) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            writer.write(exportCSV());
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
