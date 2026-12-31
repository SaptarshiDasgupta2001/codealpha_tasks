
import java.util.*;

class Stock {
    private String symbol;
    private String companyName;
    private double price;

    Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public void updatePrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public void displayStock() {
        System.out.printf("%-10s %-20s Rs. %.2f%n",
                symbol, companyName, price);
    }
}

class Transaction {
    String type;
    String symbol;
    int quantity;
    double price;
    double total;
    String date;

    Transaction(String type, String symbol, int quantity,
                double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.total = quantity * price;
        this.date = new Date().toString();
    }

    void displayTransaction() {
        System.out.printf("%-8s %-10s %-10d Rs. %-10.2f Rs. %.2f%n",
                type, symbol, quantity, price, total);
    }
}

class User {
    private String name;
    private double balance;

    private HashMap<String, Integer> portfolio = new HashMap<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void buyStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        double cost = stock.getPrice() * quantity;

        if (balance >= cost) {
            balance -= cost;

            portfolio.put(
                stock.getSymbol(),
                portfolio.getOrDefault(stock.getSymbol(), 0) + quantity
            );

            transactions.add(new Transaction(
                "BUY", stock.getSymbol(), quantity, stock.getPrice()
            ));

            System.out.println("Stock purchased successfully!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);

        if (owned >= quantity) {

            balance += stock.getPrice() * quantity;

            portfolio.put(stock.getSymbol(), owned - quantity);

            transactions.add(new Transaction(
                "SELL", stock.getSymbol(), quantity, stock.getPrice()
            ));

            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("You do not own enough shares!");
        }
    }

    public void displayPortfolio(HashMap<String, Stock> market) {

        double investmentValue = 0;

        System.out.println("\n========== MY PORTFOLIO ==========");
        System.out.println("Stock       Quantity    Market Value");

        for (String symbol : portfolio.keySet()) {

            int quantity = portfolio.get(symbol);

            if (quantity > 0) {
                Stock stock = market.get(symbol);

                double value = quantity * stock.getPrice();
                investmentValue += value;

                System.out.printf("%-12s %-12d Rs. %.2f%n",
                        symbol, quantity, value);
            }
        }

        System.out.println("----------------------------------");
        System.out.printf("Available Cash: Rs. %.2f%n", balance);
        System.out.printf("Investment Value: Rs. %.2f%n",
                investmentValue);
        System.out.printf("Total Portfolio Value: Rs. %.2f%n",
                balance + investmentValue);
        System.out.println("==================================");
    }

    public void displayTransactions() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("Type     Symbol     Quantity   Price       Total");

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }

    public double getBalance() {
        return balance;
    }

    public double getInvestmentValue(HashMap<String, Stock> market) {
        double value = 0;

        for (String symbol : portfolio.keySet()) {
            Stock stock = market.get(symbol);
            value += portfolio.get(symbol) * stock.getPrice();
        }

        return value;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Stock> market = new HashMap<>();

        market.put("TCS", new Stock("TCS", "Tata Consultancy", 3500));
        market.put("INFY", new Stock("INFY", "Infosys", 1500));
        market.put("RELIANCE", new Stock("RELIANCE", "Reliance", 2900));
        market.put("WIPRO", new Stock("WIPRO", "Wipro", 500));
        market.put("HDFC", new Stock("HDFC", "HDFC Bank", 1700));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new User(name, 100000);

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. Update Stock Price");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nSymbol     Company              Price");
                    System.out.println("---------------------------------------------");

                    for (Stock s : market.values()) {
                        s.displayStock();
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    Stock buyStock = market.get(buySymbol);

                    if (buyStock != null) {
                        System.out.print("Enter quantity: ");
                        int buyQty = sc.nextInt();

                        user.buyStock(buyStock, buyQty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    Stock sellStock = market.get(sellSymbol);

                    if (sellStock != null) {
                        System.out.print("Enter quantity: ");
                        int sellQty = sc.nextInt();

                        user.sellStock(sellStock, sellQty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 4:
                    user.displayPortfolio(market);
                    break;

                case 5:
                    user.displayTransactions();
                    break;

                case 6:
                    System.out.print("Enter stock symbol: ");
                    String symbol = sc.next().toUpperCase();

                    Stock stock = market.get(symbol);

                    if (stock != null) {
                        System.out.print("Enter new price: ");
                        double newPrice = sc.nextDouble();

                        if (newPrice > 0) {
                            stock.updatePrice(newPrice);
                            System.out.println("Stock price updated!");
                        } else {
                            System.out.println("Invalid price!");
                        }
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 7:
                    System.out.println("Thank you, " + name + "!");
                    System.out.println("Exiting Stock Trading Platform...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
