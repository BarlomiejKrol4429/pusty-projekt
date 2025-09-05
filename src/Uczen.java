public class Uczen extends Osoba{
    private static int liczbaUczniow;
    private int nrUcznia;

    public Uczen(String nazwisko, String imie) {
        super(nazwisko, imie);
        liczbaUczniow++;
        nrUcznia = liczbaUczniow;
    }

    @Override
    public String toString() {
        return "Uczen{" +getImie() + getNazwisko() +
                "liczbaUczniow=" + liczbaUczniow +
                ", nrUcznia=" + nrUcznia +
                '}';
    }
}
