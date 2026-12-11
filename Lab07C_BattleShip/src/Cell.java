public class Cell
{
    private boolean hasShip;
    private boolean hit;

    public Cell()
    {
        hasShip = false;
        hit = false;
    }

    public boolean hasShip()
    {
        return hasShip;
    }

    public void setHasShip(boolean hasShip)
    {
        this.hasShip = hasShip;
    }

    public boolean isHit()
    {
        return hit;
    }

    public void setHit(boolean hit)
    {
        this.hit = hit;
    }
}