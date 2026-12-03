
package CheckOutRushGame;


public class GroceryItemTest extends student.TestCase
{
    private GroceryItem item;

    public void setUp()
    {
        item = new GroceryItem(GroceryLib.PRINGLES);
    }

    public void testConstructor()
    {
        assertNotNull(item);
        assertEquals("Pringles Chips", item.getName());
        assertEquals(2.50, item.getPrice(), 0.001);
    }

    public void testConstructorDifferentItems()
    {
        GroceryItem banana = new GroceryItem(GroceryLib.BANANA);

        assertEquals("Banana", banana.getName());
        assertEquals(0.25, banana.getPrice(), 0.001);

        GroceryItem cola = new GroceryItem(GroceryLib.COCA_COLA);

        assertEquals("Coca-Cola", cola.getName());
        assertEquals(2.00, cola.getPrice(), 0.001);
    }

    public void testLaterDayPriceAndSaleRoundToCents()
    {
        GroceryItem regular = new GroceryItem(GroceryLib.DORITOS, 2, false);
        GroceryItem sale = new GroceryItem(GroceryLib.DORITOS, 2, true);

        assertEquals(3.61, regular.getPrice(), 0.001);
        assertEquals(2.89, sale.getPrice(), 0.001);
        assertEquals("Doritos Chips - $2.89 (sale, was $3.61)", sale.toString());
        assertEquals(3.50, new GroceryItem(GroceryLib.DORITOS).getPrice(), 0.001);
    }

    public void testConstructorNull()
    {
        try
        {
            new GroceryItem(null);
            fail("Expected IllegalArgumentException");
        }
        catch (IllegalArgumentException e)
        {
            assertNotNull(e);
        }
    }

    public void testGetName()
    {
        assertEquals("Pringles Chips", item.getName());
    }

    public void testGetPrice()
    {
        assertEquals(2.50, item.getPrice(), 0.001);
    }

    public void testToString()
    {
        assertEquals("Pringles Chips - $2.50", item.toString());
    }

    public void testToStringDifferentPrice()
    {
        GroceryItem banana = new GroceryItem(GroceryLib.BANANA);

        assertEquals("Banana - $0.25", banana.toString());
    }
}
