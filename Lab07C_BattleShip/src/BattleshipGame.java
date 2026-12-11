public class BattleshipGame
{
    private Board board;
    private GameStatus status;
    private RandomShipGenerator shipGenerator;

    public BattleshipGame()
    {
        startNewGame();
    }

    public void startNewGame()
    {
        board = new Board();
        status = new GameStatus();
        shipGenerator = new RandomShipGenerator();

        shipGenerator.placeShips(board);
    }

    public boolean fireAt(int row, int col)
    {
        Cell cell = board.getCell(row, col);

        if (cell.isHit())
        {
            return false;
        }

        boolean hit = board.fireAt(row, col);

        if (hit)
        {
            status.recordHit();
        }
        else
        {
            status.recordMiss();
        }

        return hit;
    }

    public Board getBoard()
    {
        return board;
    }

    public GameStatus getStatus()
    {
        return status;
    }

    public boolean hasWon()
    {
        return board.allShipsSunk();
    }

    public boolean hasLost()
    {
        return status.hasLost();
    }

    public Ship getSunkShip()
    {
        for (Ship ship : board.getShips())
        {
            if (ship.isSunk())
            {
                return ship;
            }
        }

        return null;
    }

    public int getMissCount()
    {
        return status.getMissCount();
    }

    public int getStrikeCount()
    {
        return status.getStrikeCount();
    }

    public int getTotalHits()
    {
        return status.getTotalHits();
    }

    public int getTotalMisses()
    {
        return status.getTotalMisses();
    }
}