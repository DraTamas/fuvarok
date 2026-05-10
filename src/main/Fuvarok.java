package main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Fuvarok {

    private static List<Fuvar> autok = new ArrayList<>();
<<<<<<< HEAD

    public static void main(String[] args) throws IOException {

        Path path = Path.of("fuvarok.csv");
        List<String> sorok = Files.readAllLines(path);
=======
    
    public static void main(String[] args) throws IOException {
        Path path = Path.of("fuvarok.csv");
        
        List<String> sorok = Files.readAllLines(path);
        
>>>>>>> 21b35f16af7f16a7e5e637a21c9bf6624f5f89b8
        for (String sor : sorok) {
            String[] s = sor.split(";");
            String rsz = s[0];
            int idoMasodperc = Integer.parseInt(s[1]);
            double osszegEuro = Double.parseDouble(s[2]);
            FizetesiMod fizetesiMod = FizetesiMod.valueOf(s[3].toUpperCase());
<<<<<<< HEAD
            Fuvar auto = new Fuvar(rsz,idoMasodperc,osszegEuro,fizetesiMod);
=======
            Fuvar auto = new Fuvar(rsz, idoMasodperc, osszegEuro, fizetesiMod);
>>>>>>> 21b35f16af7f16a7e5e637a21c9bf6624f5f89b8
            autok.add(auto);
        }
        feladatok();
    }
<<<<<<< HEAD
    private static void feladatok() {
        double osszeg = 0;

        for (Fuvar auto : autok) {
            osszeg += auto.getOsszegEuro();
        }

        System.out.printf("Összes fuvar értéke: %.2f €%n", osszeg);
        Fuvar maxAuto = autok.get(0);
        for (Fuvar auto : autok) {
            if (auto.getOsszegEuro() > maxAuto.getOsszegEuro()) {
                maxAuto = auto;
            }
        }
        System.out.println(
                "Legdrágább fuvar rendszáma: " + maxAuto.getRsz()
        );
        Fuvar minAuto = autok.get(0);
        for (Fuvar auto : autok) {
            if (auto.getOsszegEuro() < minAuto.getOsszegEuro()) {
                minAuto = auto;
            }
        }
        double forint =
                minAuto.getOsszegEuro() * 356;
        System.out.println("Legolcsóbb fuvar forintban: " + forint + " Ft");
        int kartyasDb = 0;
        for (Fuvar auto : autok) {
            if (auto.getFizetesiMod() == FizetesiMod.KARTYA) {
                kartyasDb++;
            }
        }
        System.out.println("Kártyás:" + kartyasDb);
        
        int keszpenzDb = 0;
        int utalasDb = 0;
        int csekkDb = 0;
        int ismeretlenDb = 0;

        for (Fuvar auto : autok) {
            if (auto.getFizetesiMod() == FizetesiMod.KESZPENZ) {
                keszpenzDb++;
            }
            if (auto.getFizetesiMod() == FizetesiMod.UTALAS) {
                utalasDb++;
            }
            if (auto.getFizetesiMod() == FizetesiMod.CSEKK) {
                csekkDb++;
            }
            if (auto.getFizetesiMod() == FizetesiMod.ISMERETLENFM) {
                ismeretlenDb++;
            }
        }
        System.out.println("Készpénzes: " + keszpenzDb);
        System.out.println("Utalásos: " + utalasDb);
        System.out.println("Csekkes: " + csekkDb);
        System.out.println("Ismeretlen: " + ismeretlenDb);
        String[] rendszamok = new String[autok.size()];

        int AutoDb = 0;
        for (Fuvar auto : autok) {
            boolean van = false;
            for (int i = 0; i < AutoDb; i++) {
                if (rendszamok[i].equals(auto.getRsz())) {
                    van = true;
                }
            }
            if (!van) {
                rendszamok[AutoDb] = auto.getRsz();
                AutoDb++;
            }
        }
        System.out.println("Hány darab autó van a rendszerben: " + AutoDb);
        
        FizetesiMod[] modok = new FizetesiMod[autok.size()]; 
        int FmDb = 0;
        
        for (Fuvar auto : autok) {
            boolean van = false;
            for (int i = 0; i < FmDb; i++) {
                if (modok[i] == auto.getFizetesiMod()) {
                    van = true;
                }
            }
            if (!van) {
                modok[FmDb] = auto.getFizetesiMod();
                FmDb++;
            }
        }
        System.out.println("Hány féle fizetési mód van: " + FmDb);        
            }
    
=======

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
>>>>>>> 21b35f16af7f16a7e5e637a21c9bf6624f5f89b8
}