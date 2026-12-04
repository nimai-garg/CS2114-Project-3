package CheckOutRushGame;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public final class ToolClass
{
    private static final String END_OF_INPUT = "\n";
    private static final ArrayBlockingQueue<String> lines =
        new ArrayBlockingQueue<>(1);
    private static boolean readerStarted;

    public static void print(String txt)
    {
        System.out.print(txt);
    }

    public static void println(String txt)
    {
        System.out.println(txt);
    }

    public static String readInput()
    {
        return readInput(0);
    }

    static String readInput(long timeoutMillis)
    {
        if (!readerStarted)
        {
            Thread reader = new Thread(ToolClass::readLines, "checkout-input");
            reader.setDaemon(true);
            reader.start();
            readerStarted = true;
        }
        try
        {
            String line = timeoutMillis == 0
                ? lines.take() : lines.poll(timeoutMillis, TimeUnit.MILLISECONDS);
            if (END_OF_INPUT.equals(line))
            {
                lines.add(END_OF_INPUT);
                throw new NoSuchElementException();
            }
            return line;
        }
        catch (InterruptedException exception)
        {
            Thread.currentThread().interrupt();
            throw new NoSuchElementException("Console input interrupted.");
        }
    }

    private static void readLines()
    {
        Scanner scanner = new Scanner(System.in);
        try
        {
            while (scanner.hasNextLine())
            {
                lines.put(scanner.nextLine().trim());
            }
            lines.put(END_OF_INPUT);
        }
        catch (InterruptedException exception)
        {
            Thread.currentThread().interrupt();
        }
    }

    public static int randomInt(int min, int max) {
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    public static int askOption(String prompt, int min, int max)
    {
        int option = -1;
        while (true)
        {
            println(prompt);
            print("> Enter choice: ");
            try
            {
                option = Integer.parseInt(readInput());
            }
            catch (NullPointerException e)
            {
                println("Please enter a number.");
                continue;
            }
            catch (NumberFormatException e)
            {
                println("Please enter a valid integer.");
                continue;
            }
            if (option < min)
            {
                println("Please enter an integer no less than " + min + ".");
            }
            else if (option > max)
            {
                println("Please enter an integer no more than " + max + ".");
            }
            else {
                break;
            }
        }
        return option;
    }

    public static int askOption(String[] options, int min, int max)
    {
        int option = -1;
        while (true)
        {
            println("");
            println("=== MENU ===");
            for (int i = 0; i < options.length; i++) {
                println(" [" + (i + 1) + "] " + options[i]);
            }
            print("\n> Enter choice: ");
            try
            {
                option = Integer.parseInt(readInput());
            }
            catch (NullPointerException e)
            {
                println("Please enter a number.");
                continue;
            }
            catch (NumberFormatException e)
            {
                println("Please enter a valid integer.");
                continue;
            }
            if (option < min)
            {
                println("Please enter an integer no less than " + min + ".");
            }
            else if (option > max)
            {
                println("Please enter an integer no more than " + max + ".");
            }
            else {
                break;
            }
        }
        return option;
    }
}
