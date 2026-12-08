import java.io.FileNotFoundException; // We do this and throws becuase the file may not be there, so we just pass or "throw" it out.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        Backtester bt = new Backtester(); //Type is backTester. Holds a Backtester object.

        Scanner input = new Scanner(System.in); //Reads the keyboard, not the file! Still confused me though (youtube tutorial) but you type it in and it gives it
        // Like an input in python
        System.out.print("Price file: "); //using this to have them type on the same line, for convenience
        String file = input.nextLine();
        System.out.print("Short window: ");
        int shortWin = input.nextInt(); //Waits for user to type and enter, then returns (better word gives back) the int.
        System.out.print("Long window: ");
        int longWin = input.nextInt(); //Asking for file first because of potential bugs.

        bt.loadData(file); //Load data is the method from Backtester

        System.out.println("Loaded rows: " + bt.getData().size()); //Checking that all rows loaded.

        bt.run(shortWin, longWin); //works because we are calling a method that prints for us already!

    }

}