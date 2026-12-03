package CheckOutRushGame;

public class Player
{
    private double totalRating;
    private int ratingCount;
    private int checkoutAttempts;
    private int accurateCheckouts;

    public void updateReputation(double rating)
    {
        if (Double.isNaN(rating) || Double.isInfinite(rating)
            || rating < 0 || rating > 5)
        {
            throw new IllegalArgumentException("Rating must be between 0 and 5.");
        }
        totalRating += rating;
        ratingCount++;
    }

    public double getReputation()
    {
        if (ratingCount == 0)
        {
            return 0;
        }
        return totalRating / ratingCount;
    }

    void recordCheckout(boolean accurate)
    {
        checkoutAttempts++;
        if (accurate)
        {
            accurateCheckouts++;
        }
    }

    public double getCheckoutAccuracy()
    {
        if (checkoutAttempts == 0)
        {
            return 0;
        }
        return 100.0 * accurateCheckouts / checkoutAttempts;
    }

    public int getRatingCount()
    {
        return ratingCount;
    }
}
