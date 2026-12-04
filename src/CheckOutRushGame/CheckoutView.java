package CheckOutRushGame;

import java.util.List;
import java.util.Locale;

public class CheckoutView
{
    public CheckoutView()
    {
    }


    public int chooseLaneAction()
    {
        return ToolClass
            .askOption(new String[] { "Next customer", "Switch lane" }, 1, 2);
    }


    public void displayTimer(double seconds)
    {
        int remaining = Math.max(0, (int)Math.ceil(seconds));

        int minutes = remaining / 60;
        int secs = remaining % 60;

        System.out.printf("Time remaining: %02d:%02d%n", minutes, secs);
    }


    void displayTimerTick(double seconds)
    {
        displayMessage("");
        displayTimer(seconds);
        ToolClass.print("> ");
    }


    public void displayPlayerInfo(Player player)
    {
        System.out.println("==========================================");
        if (player.getRatingCount() == 0)
        {
            displayMessage("Reputation and accuracy appear after the first checkout.");
        }
        else
        {
            System.out.printf(Locale.US, "Reputation: %.2f / 5.00 | Accuracy: %.0f%%%n",
                player.getReputation(), player.getCheckoutAccuracy());
        }
        System.out.println("==========================================");
    }


    public void displayMessage(String message)
    {
        ToolClass.println(message);
    }


    public void displayDay(int day)
    {
        displayMessage("\nCheckout Rush | Day " + day + " of 7\n");
    }


    public void displayCustomer(Customer customer)
    {
        displayMessage("");
        displayMessage(customer.toString());
        displayMessage("Use cart to review scanned prices or calc 2.50 + 3.25 to calculate.");
    }


    public void displayScannedItem(GroceryItem item)
    {
        displayMessage(item.toString());
    }


    public void displayScannedItems(List<GroceryItem> items)
    {
        if (items.isEmpty())
        {
            displayMessage("No items scanned yet.");
            return;
        }
        displayMessage("Scanned items:");
        for (GroceryItem item : items)
        {
            displayScannedItem(item);
        }
    }


    public void displayStatus(CheckoutSession session)
    {
        Customer customer = session.getCurrentCustomer();
        if (customer == null)
        {
            displayLaneStatus(session);
            return;
        }
        displayMessage("");
        displayTimer(session.getRemainingSeconds());
        if (customer.getItemCount() > 0)
        {
            displayMessage("Type scan for the next item. Items left: "
                + customer.getItemCount());
        }
        else if (session.isAwaitingChange())
        {
            System.out.printf(Locale.US, "Customer pays $%.2f. Enter change:%n",
                session.getCashGiven());
        }
        else
        {
            displayMessage("Enter the grocery total. Use the sale price for marked items.");
        }
        ToolClass.print("\n> ");
    }


    private void displayLaneStatus(CheckoutSession session)
    {
        displayPlayerInfo(session.getPlayer());
        String lane = session.isExpressLaneActive() ? "Express" : "Regular";
        System.out.printf(
            "Active lane: %s | Regular waiting: %d | Express waiting (3 items or fewer): %d%n",
            lane,
            session.getRegularQueueSize(),
            session.getExpressQueueSize());
    }


    public void displayShiftResult(int day, boolean timedOut)
    {
        displayMessage("");
        if (timedOut)
        {
            displayMessage("Time expired on Day " + day + ". You were fired.");
        }
        else
        {
            displayMessage("Day " + day + " complete. Both lanes are clear.");
        }
    }


    public void displayCheckoutResult(CheckoutSession session)
    {
        displayMessage("");
        System.out.printf(
            "Customer rating: %.2f / 5.00 | Reputation: %.2f / 5.00%n",
            session.getLastRating(),
            session.getPlayer().getReputation());
    }


    public void displayGameResult(CheckoutGame game)
    {
        displayMessage("");
        if (game.isWon())
        {
            displayMessage("Career complete. You finished all seven shifts!");
        }
        System.out.printf(Locale.US,
            "Final reputation: %.2f / 5.00%n",
            game.getPlayer().getReputation());
        System.out.printf(Locale.US, "Final checkout accuracy: %.0f%%%n",
            game.getPlayer().getCheckoutAccuracy());
        System.out.printf(Locale.US,
            "Highest reputation: %.2f / 5.00%n",
            game.getHighestReputation());
    }
}
