import java.util.ArrayList;

public class Ship
{
    private int size;
    private int hits;
    private ArrayList<Cell> cells;

    public Ship(int size)
    {
        this.size = size;
        this.hits = 0;
        this.cells = new ArrayList<>();
    }

    public int getSize()
    {
        return size;
    }

    public int getHits()
    {
        return hits;
    }

    public void addCell(Cell cell)
    {
        cells.add(cell);
    }

    public ArrayList<Cell> getCells()
    {
        return cells;
    }

    public void registerHit()
    {
        hits++;
    }

    public boolean isSunk()
    {
        return hits >= size;
    }
}