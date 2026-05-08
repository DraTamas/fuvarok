package main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Fuvarok {

    private static List<Fuvar> autok = new ArrayList<>();
    
    public static void main(String[] args) throws IOException {
        Path path = Path.of("fuvarok.csv");
        
        List<String> sorok = Files.readAllLines(path);
        
        for (String sor : sorok) {
            String[] s = sor.split(";");
            String rsz = s[0];
            int idoMasodperc = Integer.parseInt(s[1]);
            double osszegEuro = Double.parseDouble(s[2]);
            FizetesiMod fizetesiMod = FizetesiMod.valueOf(s[3].toUpperCase());
            Fuvar auto = new Fuvar(rsz, idoMasodperc, osszegEuro, fizetesiMod);
            autok.add(auto);
        }
        feladatok();
    }

    private static void feladatok() {

    double osszeg = 0;

    for (Fuvar auto : autok) {
        osszeg += auto.getOsszegEuro();
    }

    System.out.println("Összes fuvar értéke: " + osszeg + " €");

    Fuvar maxAuto = autok.get(0);

    for (Fuvar auto : autok) {
        if (auto.getOsszegEuro() > maxAuto.getOsszegEuro()) {
            maxAuto = auto;
        }
    }
    System.out.println("Legdrágább fuvar rendszáma: " + maxAuto.getRsz());
    
    
    Fuvar minAuto = autok.get(0);
    
    for(Fuvar auto : autok) {
    if (auto.getOsszegEuro() < minAuto.getOsszegEuro()) {
        minAuto = auto;
        }
    }
    double forint = minAuto.getOsszegEuro() * 356;
   
   System.out.println("Legolcsóbb fuvar: " + forint + " Ft");
    }      
}