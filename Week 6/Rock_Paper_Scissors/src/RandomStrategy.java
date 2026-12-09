import java.util.Random;

public class RandomStrategy implements Strategy
{
    private Random random = new Random();

    @Override
    public String getMove(String playerMove)
    {
        int choice = random.nextInt(3);

        switch(choice)
        {
            case 0:
                return "R";

            case 1:
                return "P";

            default:
                return "S";
        }
    }
}