import java.util.*;

class Card {
    private String symbol;
    private int number;

    public Card(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    public String getSymbol() { return symbol; }
    public int getNumber() { return number; }

    @Override
    public String toString() {
        return symbol + " " + number;
    }
}

public class CollectAndGroupCards {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number of Cards :");
        int n = Integer.parseInt(sc.nextLine().trim());

        // TreeMap keeps the symbols sorted alphabetically automatically.
        // Each symbol maps to the list of cards that share that symbol.
        Map<String, List<Card>> cardMap = new TreeMap<>();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter card " + i + ":");
            String symbol = sc.nextLine().trim();
            int number = Integer.parseInt(sc.nextLine().trim());

            Card card = new Card(symbol, number);

            // group by symbol - create the list on first occurrence
            cardMap.computeIfAbsent(symbol, k -> new ArrayList<>()).add(card);
        }

        System.out.println("Distinct Symbols are :");
        StringBuilder symbols = new StringBuilder();
        for (String symbol : cardMap.keySet()) {
            symbols.append(symbol).append(" ");
        }
        System.out.println(symbols.toString().trim());

        for (Map.Entry<String, List<Card>> entry : cardMap.entrySet()) {
            String symbol = entry.getKey();
            List<Card> cards = entry.getValue();

            System.out.println("Cards in " + symbol + " Symbol");

            int sum = 0;
            for (Card c : cards) {
                System.out.println(c);
                sum += c.getNumber();
            }

            System.out.println("Number of cards : " + cards.size());
            System.out.println("Sum of Numbers : " + sum);
        }

        sc.close();
    }
}
