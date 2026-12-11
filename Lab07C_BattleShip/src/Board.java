import java.util.ArrayList;

public class Board
{
    private Cell[][] grid;
    private ArrayList<Ship> ships;

    public Board()
    {
        grid = new Cell[10][10];
        ships = new ArrayList<>();

        for (int row = 0; row < 10; row++)
        {
            for (int col = 0; col < 10; col++)
            {
                grid[row][col] = new Cell();
            }
        }
    }

    public Cell getCell(int row, int col)
    {
        return grid[row][col];
    }

    public void addShip(Ship ship)
    {
        ships.add(ship);
    }

    public ArrayList<Ship> getShips()
    {
        return ships;
    }

    public boolean fireAt(int row, int col)
    {
        Cell cell = grid[row][col];

        if (cell.isHit())
        {
            return false;
        }

        cell.setHit(true);

        if (cell.hasShip())
        {
            for (Ship ship : ships)
            {
                if (ship.getCells().contains(cell))
                {
                    ship.registerHit();
                    break;
                }
            }

            return true;
        }

        return false;
    }

    public boolean allShipsSunk()
    {
        for (Ship ship : ships)
        {
            if (!ship.isSunk())
            {
                return false;
            }
        }

        return true;
    }
}