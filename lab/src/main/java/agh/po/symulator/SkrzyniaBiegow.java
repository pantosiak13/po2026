package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent // -1 wsteczny 0 luz
{
    // V = A * obroty * przelozenie
    private static final double przelozenieStale = 0.5;
    private static final double przelozeniewstecz = -0.5;
    public static final int wsteczny = -1;
    public static final int luz = 0;
    private int aktualnyBieg;
    private final int iloscBiegow;
    private double aktualnePrzelozenie;
    private final Sprzeglo podlaczoneSprzeglo;

    public SkrzyniaBiegow(String nazwa, double waga, double cena, int iloscBiegow, Sprzeglo podlaczoneSprzeglo)
    {
        super(nazwa, waga, cena);
        if (iloscBiegow < 1)
        {
            throw new IllegalArgumentException("Co najmniej 1 bieg");
        }
        if (podlaczoneSprzeglo == null)
        {
            throw new IllegalArgumentException("Sprzeglo musi byc!!!");
        }
        this.iloscBiegow = iloscBiegow;
        this.podlaczoneSprzeglo = podlaczoneSprzeglo;
        this.aktualnyBieg = luz;
        this.aktualnePrzelozenie = 0.0;
    }
    private void aktualizujPrzelozenie()
    {
        if (aktualnyBieg == wsteczny)
            aktualnePrzelozenie = przelozeniewstecz;
        else
        aktualnePrzelozenie = aktualnyBieg * przelozenieStale;
    }

    public void zwiekszBieg() throws Exception
    {
        sprawdzSprzeglo();
        if (aktualnyBieg < iloscBiegow)
        {
            aktualnyBieg++;
            aktualizujPrzelozenie();
        }
    }

    public void zmniejszBieg() throws Exception
    {
        sprawdzSprzeglo();
        if (aktualnyBieg > wsteczny)
        {
            aktualnyBieg--;
            aktualizujPrzelozenie();
        }
    }

    private void sprawdzSprzeglo() throws Exception
    {
        if (!podlaczoneSprzeglo.isWcisniete())
        {
            throw new Exception("Wcisnij sprzeglo!!!");
        }
    }

    public int getAktBieg() { return aktualnyBieg; }
    public double getAktPrzelozenie() { return aktualnePrzelozenie; }
    public int getIloscBiegow() { return iloscBiegow; }
    public Sprzeglo getSprzeglo() { return podlaczoneSprzeglo; }
    public boolean isWsteczny() { return aktualnyBieg == wsteczny; }
}