import java.util.ArrayList;
import java.util.Scanner;

class Expense
{
    String.category;
    double.amaount;

    Expense (String category, double amaount )
    {
        this.category = category;
        this.amaount = amaount;
    }


    void display()
    {
    System.out.print
    (
        " Category: "+ category +
        "Amount: " + amaount 
    );
    }
}

public class ExpenseTracker 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        Array<Expense>expense = new Arraylist<>();

        System.out.println("Enter expense category: ");
        String category = sc.nextLine();

        System.out.println( "Enter amaount: ");
        double.amount = sc.nextDouble();

        expense.add(Expense(Category, Amount ));

        double total = 0;

        System.out.println("\nExpense Details:");

        for(Expense e : expense)
        {
            e.display();
            total+= e.amount;
        }

        System.out.println("Total Expense: $"+ total);

        sc.close();
    }
}