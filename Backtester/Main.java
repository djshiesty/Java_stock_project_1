import java.io.FileNotFoundException; // We do this and throws becuase the file may not be there, so we just pass or "throw" it out.

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        Backtester bt = new Backtester(); //Type is backTester. Holds a Backtester object.

        bt.loadData("spy.csv"); //Load data is the method from Backtester

        System.out.println(bt.getData().size()); //Checking that all rows loaded.

        System.out.println(bt.getData().get(0)); //No get method in backtester so we use getData to get the 1st row index 0
        System.out.println(bt.getData().get(1)); //Same as last but for index 1, 2nd row
        System.out.println(bt.getData().get(2)); //Same as last but for index 2, 3rd row

        System.out.println(bt.movingAverage(49, 50));

    }

}