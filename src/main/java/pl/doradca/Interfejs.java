package pl.doradca;

import java.util.Map;

// napisy i symboliczne opcje z drl
public interface Interfejs {

    <T> T pytaj(String tytul, String tresc, Map<T, String> opcje, T domyslna, String przycisk);

    void pokazWynik(String tytul, String naglowek, String nazwa, String opis, String przycisk);
}
