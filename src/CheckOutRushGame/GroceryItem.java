
package CheckOutRushGame;

import java.util.Locale;

public class GroceryItem
{
    private final String name;
    private final long regularCents;
    private final long priceCents;

    public GroceryItem(GroceryLib item)
    {
        this(item, 1, false);
    }


    GroceryItem(GroceryLib item, int day, boolean onSale)
    {
        if (item == null)
        {
            throw new IllegalArgumentException("Grocery item cannot be null.");
        }

        if (day < 1 || day > 7)
        {
            throw new IllegalArgumentException("Day must be between 1 and 7.");
        }

        name = item.getName();
        long baseCents = Math.round(item.getPrice() * 100);
        int pricePercent = 100 + 3 * (day - 1);
        regularCents = (baseCents * pricePercent + 50) / 100;
        priceCents = onSale ? (regularCents * 80 + 50) / 100 : regularCents;
    }


    public String getName()
    {
        return name;
    }


    public double getPrice()
    {
        return priceCents / 100.0;
    }


    long getPriceCents()
    {
        return priceCents;
    }


    @Override
    public String toString()
    {
        if (priceCents < regularCents)
        {
            return String.format(Locale.US, "%s - $%.2f (sale, was $%.2f)",
                name, getPrice(), regularCents / 100.0);
        }
        return String.format(Locale.US, "%s - $%.2f", name, getPrice());
    }
}
