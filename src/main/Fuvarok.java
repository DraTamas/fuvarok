package main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Fuvarok {

    private static List<Auto> autok = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        Path path = Path.of("fuvarok.csv");
        List<String> sorok = Files.readAllLines(path);
        sorok.remove(0);
        for (String sor : sorok) {
            String[] s = sor.split(";");
            String rsz = s[0];
            int idoMasodperc = Integer.parseInt(s[1]);
            double osszegEuro = Double.parseDouble(s[2]);
            FizetesiMod fizetesiMod = FizetesiMod.valueOf(s[3].toUpperCase());
            Auto auto = new Auto(rsz, idoMasodperc, osszegEuro, fizetesiMod);
            autok.add(auto);
        }
        feladatok();
    }

    private static void feladatok() {
        final int N = autok.size();
        int i = 0;
        while (i < N && autok.get(i).getOsszegEuro() > 50) {
            i++;
        }
        String valasz = i >= N ? "igen" : "nem";
        System.out.println("Minden fuvar ára nagyobb mint 50€: " + valasz);
    }
}