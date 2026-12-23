package agh.po.dmp.scoring_PATRYK;

public record PlayerGame(Integer pins, int handicap) // pins integer bo również obsługuje NULLa (0!= NULL)
{
    public PlayerGame
    {
        if (pins != null && (pins < 0 || pins > 300))
        {
            throw new IllegalArgumentException(
                    "Wynik musi być w zakresie 0–300, podano: " + pins);
        }
        if (handicap < 0)
        {
            throw new IllegalArgumentException(
                    "Handicap musi być większy od 0, podano: " + handicap);
        }
    }
    public static PlayerGame empty()
    {
        return new PlayerGame(null, 0);
    }
    public boolean played()
    {
        if (pins != null)
            return true;
        return false;
    }
    public int score()
    {
        if (pins != null)
        {
            if (pins + handicap > 300)
            {
                return 300;
            }
                else
            {
                return pins + handicap;
            }
        }
        else
        {
            return 0;
        }
    }

}