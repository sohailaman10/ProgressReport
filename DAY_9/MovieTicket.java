package DAY_9;

class ticket {
    void display(String movie, String name, int tickets, int total) {
        System.out.println("Movie Name: " + movie);
        System.out.println("Customer Name: " + name);
        System.out.println("Number of people : " + tickets);
        System.out.println("Total Cost: " + (total * tickets));
    }
}

public class MovieTicket {
    public static void main(String[] args) {
        String movie = "OG";
        String name = "Sohail aman";
        int tickets = 3;
        int price = 150;

        ticket t = new ticket();

        t.display(movie, name, tickets, price);
    }
}
