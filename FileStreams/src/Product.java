public class Product
{
    public static final int NAME_LENGTH = 35;
    public static final int DESC_LENGTH = 75;
    public static final int ID_LENGTH = 6;

    private String name;
    private String description;
    private String ID;
    private double cost;

    public Product(String name, String description, String ID, double cost)
    {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    public String getName()
    {
        return name.trim();
    }

    public String getDescription()
    {
        return description.trim();
    }

    public String getID()
    {
        return ID.trim();
    }

    public double getCost()
    {
        return cost;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public void setCost(double cost)
    {
        this.cost = cost;
    }

    public static String pad(String data, int length)
    {
        StringBuilder sb = new StringBuilder(data);

        while(sb.length() < length)
        {
            sb.append(" ");
        }

        return sb.substring(0, length);
    }

    public String getPaddedName()
    {
        return pad(name, NAME_LENGTH);
    }

    public String getPaddedDescription()
    {
        return pad(description, DESC_LENGTH);
    }

    public String getPaddedID()
    {
        return pad(ID, ID_LENGTH);
    }

    @Override
    public String toString()
    {
        return String.format("%-35s %-75s %-6s $%.2f",
                name, description, ID, cost);
    }
}