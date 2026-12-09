# SmartTester: a Java backtester that tests whether popular retail trading rules beat buying and holding

**Summary:** This project is a demo Java program of a startup concept that backtests common retail trading strategies over a set course of time. Comparing the common Golden Cross Strategy to a simple buy-and-hold on the S&P 500, it shows how some retail trading strategies can perform worse on average compared to long-term investment strategies of "riding with the market". On SPY (an S&P 500 ETF), the strategy returned 119% while buy-and-hold returned 258%.

## How to Run
1. In Google Sheets, enter `=GOOGLEFINANCE([security name],"close",DATE(2015,1,1),TODAY(),"DAILY")` and download it as a CSV (Done for you in the repo)
2. Put the CSV in the project's root folder.
3. Run `Main.java` and enter the file name (`[file name].csv`), then the short and long moving-average windows tou would prefer.

It prints every buy and sell, then a report comparing the strategy to buy-and-hold.

## How It Works
- **PriceDay** stores one trading day's date and closing price.
- **Backtester**
  - `loadData` reads the CSV with `File` and `Scanner`, splits each line at the comma into `date` and `close`, and stores each day in an `ArrayList<PriceDay>`.
  - `movingAverage` sums the closing prices in a window and divides by its length to get the simple moving average.
  - `run` starts with $10,000 cash. It buys when the short average rises above the long one and sells when it drops below. A `holding` variable makes it act only on the day the averages cross. It also tracks the worst drop from a peak (max drawdown) for both the strategy and buy-and-hold.
- **Main** reads the user's inputs with `Scanner(System.in)`.

## Results (SPY, 50/200 days, Oct 2015 – Dec 2026)
| | Strategy | Buy & Hold |
|---|---|---|
| Final value | $21,936.28 | $35,818.37 |
| Return | 119.36% | 258.18% |
| Max drawdown | 34.1% | 34.1% |

The program made 5 trades, and had a 60% win rate. The drawdowns match because the sell signal fired on 3/30/2020, a week after the COVID crash bottomed, so the strategy endured the entire trough; however it did avoid the 2022 bear market. The 60% win rate is also a result of Systemic return from the market (Beta) and not from idiosyncratic risk or return independent of overall market gains (Alpha).


## Challenges
- **FileNotFoundException:** the CSV was in a subfolder instead of the root folder initially.
- **`!!holding`:** the double negative meant the program would never buy.
- **Printing a `void` method:** `run` returns nothing, so `println(bt.run(...))` failed.
- **Scope:** I used the loop variable `i` after the loop, where it no longer exists.
- **Integer division:** `wins / trades` needed a `(double)` cast.
- **Debugging my code** This was especially difficult

## Limitations and Next Steps
1. The Prices exclude dividends and fees, which would manipulate/skew the data
2. Because Moving Averages are known to lag behind Sharp crashes, the strategy reacts after the jump and not before.
3. The code is not scalable until I re-edit Backtester.java and add more complexity to the project. For example, with the startup idea, it could have been better programmed to handle changes in code or new additions.
4. Next: More rules (like RSI), fees, charts, and live data, and maybe pricing options or derivatives (generally), with other Quantitative methods.

## Source usage
- **Google:** Helped figure out ArrayLists in trading stocks for Java.
- **YouTube:** How I could compute moving averages and drawdowns, and how `Scanner(System.in)` reads keyboard input.
- https://www.youtube.com/watch?v=VCLqEWJEq5E, 
- **AI (Gemini):** Helped me debug my code.
