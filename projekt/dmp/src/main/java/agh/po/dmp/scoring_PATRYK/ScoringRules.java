package agh.po.dmp.scoring_PATRYK;

import java.util.List;

public record ScoringRules(int duelWin, int duelDraw, int duelLoss,
                           int totalWin, int totalDraw, int totalLoss,
                           List<Integer> topBonuses,
                           int handicapValue,
                           int playersPerGame, int minPlayers) //klasa przechowujaca dane
{
    public static ScoringRules defaults() //domyślnie dla DMP
    {
        return new ScoringRules(2, 1, 0, 5, 2, 0, List.of(3, 2, 1), 8, 4, 3);
    }
    public int maxMatchPoints() //maks punktow za wygrany mecz w polsce to 13
    {
        return playersPerGame * duelWin + totalWin;
    }
}
