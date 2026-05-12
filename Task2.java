
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// Class to represent Stock
class Stock {

    String stockName;
    double price;

    Stock(String stockName, double price) {
        this.stockName = stockName;
        this.price = price;
    }
}

// Class to represent User Portfolio
class Portfolio {

    HashMap<String, Integer> holdings = new HashMap<>();
    double balance = 10000; // Initial balance

    // Buy stocks
    void buyStock(Stock stock, int quantity) {
        double totalCost = stock.price * quantity;

        if (totalCost <= balance) {
            balance -= totalCost;

            holdings.put(stock.stockName,
                    holdings.getOrDefault(stock.stockName, 0) + quantity);

            System.out.println("Successfully bought " + quantity + " shares of " + stock.stockName);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Sell stocks
    void sellStock(Stock stock, int quantity) {

        if (holdings.containsKey(stock.stockName)
                && holdings.get(stock.stockName) >= quantity) {

            holdings.put(stock.stockName,
                    holdings.get(stock.stockName) - quantity);

            balance += stock.price * quantity;

            System.out.println("Successfully sold " + quantity + " shares of " + stock.stockName);

        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    // Display portfolio
    void displayPortfolio(ArrayList<Stock> marketStocks) {

        System.out.println("\n===== PORTFOLIO =====");
        System.out.println("Available Balance: $" + balance);

        double totalValue = balance;

        for (String stockName : holdings.keySet()) {

            int quantity = holdings.get(stockName);

            for (Stock stock : marketStocks) {

                if (stock.stockName.equals(stockName)) {

                    double value = stock.price * quantity;

                    totalValue += value;

                    System.out.println(stockName + " : "
                            + quantity + " shares | Value = $" + value);
                }
            }
        }

        System.out.println("Total Portfolio Value: $" + totalValue);
    }
}

// Main Class
public class StockTradingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Market Stocks
        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1450));
        market.add(new Stock("Wipro", 500));
        market.add(new Stock("Reliance", 2800));

        Portfolio user = new Portfolio();

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING SYSTEM =====");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n===== MARKET DATA =====");

                    for (int i = 0; i < market.size(); i++) {

                        System.out.println((i + 1) + ". "
                                + market.get(i).stockName
                                + " - $" + market.get(i).price);
                    }
                    break;

                case 2:

                    System.out.println("\nSelect Stock to Buy:");

                    for (int i = 0; i < market.size(); i++) {

                        System.out.println((i + 1) + ". "
                                + market.get(i).stockName
                                + " - $" + market.get(i).price);
                    }

                    int buyChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    user.buyStock(market.get(buyChoice - 1), buyQty);

                    break;

                case 3:

                    System.out.println("\nSelect Stock to Sell:");

                    for (int i = 0; i < market.size(); i++) {

                        System.out.println((i + 1) + ". "
                                + market.get(i).stockName
                                + " - $" + market.get(i).price);
                    }

                    int sellChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    user.sellStock(market.get(sellChoice - 1), sellQty);

                    break;

                case 4:
                    user.displayPortfolio(market);
                    break;

                case 5:
                    System.out.println("Thank You for Using Stock Trading System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
