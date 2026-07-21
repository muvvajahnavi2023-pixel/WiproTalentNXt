import java.util.*;

class Card implements Comparable<Card> {
    private String symbol;
    private int number;

    public Card(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    public String getSymbol() { return symbol; }
    public int getNumber() { return number; }

    // Cards are compared/ordered by symbol only.
    // This makes a Set treat two cards with the same symbol as "equal",
    // so only the FIRST occurrence of each symbol is kept,
    // and the Set stays sorted alphabetically by symbol.
    @Override
    public int compareTo(Card other) {
        return this.symbol.compareTo(other.symbol);
    }

    @Override
    public String toString() {
        return symbol + " " + number;
    }
}

public class CardCollector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TreeSet keeps cards sorted by symbol and rejects duplicate symbols
        // (keeping the first one added), since Card's compareTo only checks symbol.
        Set<Card> cardSet = new TreeSet<>();

        int cardsRead = 0;

        while (cardSet.size() < 4) {
            System.out.println("Enter a card");
            String symbol = sc.nextLine().trim();
            int number = Integer.parseInt(sc.nextLine().trim());

            cardSet.add(new Card(symbol, number));
            cardsRead++;
        }

        System.out.println("Four symbols gathered in " + cardsRead + " cards");
        System.out.println("Cards in Set are :");
        for (Card c : cardSet) {
            System.out.println(c);
        }

        sc.close();
    }
}
