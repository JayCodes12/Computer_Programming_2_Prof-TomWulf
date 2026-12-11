import java.util.Random;

public class RandomShipGenerator
{
    private Random random;

    public RandomShipGenerator()
    {
        random = new Random();
    }

    public void placeShips(Board board)
    {
        int[] shipSizes = {5, 4, 3, 3, 2};

        for (int size : shipSizes)
        {
            placeShip(board, size);
        }
    }

    private void placeShip(Board board, int size)
    {
        boolean placed = false;

        while (!placed)
        {
            boolean horizontal = random.nextBoolean();

            int row = random.nextInt(10);
            int col = random.nextInt(10);

            if (canPlace(board, row, col, size, horizontal))
            {
                Ship ship = new Ship(size);

                for (int i = 0; i < size; i++)
                {
                    int r = row;
                    int c = col;

                    if (horizontal)
                    {
                        c += i;
                    }
                    else
                    {
                        r += i;
                    }

                    Cell cell = board.getCell(r, c);

                    cell.setHasShip(true);

                    ship.addCell(cell);
                }

                board.addShip(ship);
                placed = true;
            }
        }
    }

    private boolean canPlace(Board board,
                             int row,
                             int col,
                             int size,
                             boolean horizontal)
    {
        if (horizontal)
        {
            if (col + size > 10)
            {
                return false;
            }

            for (int i = 0; i < size; i++)
            {
                if (board.getCell(row, col + i).hasShip())
                {
                    return false;
                }
            }
        }
        else
        {
            if (row + size > 10)
            {
                return false;
            }

            for (int i = 0; i < size; i++)
            {
                if (board.getCell(row + i, col).hasShip())
                {
                    return false;
                }
            }
        }

        return true;
    }
}