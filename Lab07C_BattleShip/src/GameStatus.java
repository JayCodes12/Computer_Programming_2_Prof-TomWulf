public class GameStatus
{
    private int missCount;
    private int strikeCount;
    private int totalMisses;
    private int totalHits;

    public GameStatus()
    {
        reset();
    }

    public void recordHit()
    {
        totalHits++;
        missCount = 0;
    }

    public void recordMiss()
    {
        missCount++;
        totalMisses++;

        if (missCount >= 5)
        {
            strikeCount++;
            missCount = 0;
        }
    }

    public void reset()
    {
        missCount = 0;
        strikeCount = 0;
        totalMisses = 0;
        totalHits = 0;
    }

    public int getMissCount()
    {
        return missCount;
    }

    public int getStrikeCount()
    {
        return strikeCount;
    }

    public int getTotalMisses()
    {
        return totalMisses;
    }

    public int getTotalHits()
    {
        return totalHits;
    }

    public boolean hasLost()
    {
        return strikeCount >= 3;
    }
}