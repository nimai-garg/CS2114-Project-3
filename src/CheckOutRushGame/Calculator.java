package CheckOutRushGame;

import java.util.Locale;

public class Calculator
{
    public String calculate(String expression)
    {
        try
        {
            return String.format(Locale.US, "%.2f", evaluate(expression));
        }
        catch (IllegalArgumentException exception)
        {
            return "Error: " + exception.getMessage();
        }
    }

    public boolean locateErrors(String expression)
    {
        try
        {
            evaluate(expression);
            return false;
        }
        catch (IllegalArgumentException exception)
        {
            return true;
        }
    }

    private double evaluate(String expression)
    {
        if (expression == null || expression.isBlank())
        {
            throw new IllegalArgumentException("Expression cannot be empty.");
        }
        if (expression.length() > 256)
        {
            throw new IllegalArgumentException("Expression is too long.");
        }

        char previous = ' ';
        for (char character : expression.toCharArray())
        {
            if (Character.isWhitespace(character))
            {
                continue;
            }
            if (!isDigit(character) && !isOperator(character)
                && character != '.' && character != '(' && character != ')')
            {
                throw new IllegalArgumentException(
                    "Invalid character '" + character + "' found.");
            }
            if (isOperator(previous) && isOperator(character))
            {
                throw new IllegalArgumentException(
                    "Consecutive operators are not allowed.");
            }
            previous = character;
        }

        Parser parser = new Parser(expression);
        double result = parser.sum();
        if (parser.hasInput())
        {
            throw new IllegalArgumentException("Expected an arithmetic operator.");
        }
        return result;
    }

    private static boolean isDigit(char character)
    {
        return character >= '0' && character <= '9';
    }

    private static boolean isOperator(char character)
    {
        return character == '+' || character == '-' || character == '*'
            || character == '/';
    }

    private static class Parser
    {
        private final String expression;
        private int position;

        Parser(String expression)
        {
            this.expression = expression;
        }

        double sum()
        {
            double value = product();
            while (true)
            {
                if (take('+'))
                {
                    value = checked(value + product());
                }
                else if (take('-'))
                {
                    value = checked(value - product());
                }
                else
                {
                    return value;
                }
            }
        }

        private double product()
        {
            double value = factor();
            while (true)
            {
                if (take('*'))
                {
                    value = checked(value * factor());
                }
                else if (take('/'))
                {
                    double divisor = factor();
                    if (divisor == 0)
                    {
                        throw new IllegalArgumentException("Cannot divide by zero.");
                    }
                    value = checked(value / divisor);
                }
                else
                {
                    return value;
                }
            }
        }

        private double factor()
        {
            boolean negative = take('-');
            double value;
            if (take('('))
            {
                value = sum();
                if (!take(')'))
                {
                    throw new IllegalArgumentException("Expected a closing parenthesis.");
                }
            }
            else
            {
                value = number();
            }
            return negative ? -value : value;
        }

        private double number()
        {
            hasInput();
            int start = position;
            while (position < expression.length())
            {
                char character = expression.charAt(position);
                if (!isDigit(character) && character != '.')
                {
                    break;
                }
                position++;
            }
            try
            {
                return checked(Double.parseDouble(expression.substring(start, position)));
            }
            catch (NumberFormatException exception)
            {
                throw new IllegalArgumentException("Expected a valid number.");
            }
        }

        private double checked(double value)
        {
            if (!Double.isFinite(value) || Math.abs(value) >= Long.MAX_VALUE / 100.0)
            {
                throw new IllegalArgumentException("Result is too large.");
            }
            return value;
        }

        private boolean take(char expected)
        {
            if (hasInput() && expression.charAt(position) == expected)
            {
                position++;
                return true;
            }
            return false;
        }

        private boolean hasInput()
        {
            while (position < expression.length()
                && Character.isWhitespace(expression.charAt(position)))
            {
                position++;
            }
            return position < expression.length();
        }
    }
}
