
import java.time.LocalDateTime;
import java.util.*;

public class Main2 {

    public static void main(String[] args) {

        List<Ticket> tickets = createTickets();

        System.out.println("========== ORIGINAL TICKETS ==========");
        tickets.forEach(System.out::println);

        // TASK 1: Remove duplicates
        LinkedHashSet<Ticket> uniqueTickets =
                new LinkedHashSet<>(tickets);

        System.out.println("\n========== TASK 1: REMOVE DUPLICATES ==========");
        uniqueTickets.forEach(System.out::println);

        // TASK 2: Sort tickets
        List<Ticket> sortedTickets =
                new ArrayList<>(uniqueTickets);

        sortedTickets.sort(
                Comparator.comparingInt(Ticket::getPriority)
                        .reversed()
                        .thenComparing(Ticket::getCreationTime)
                        .thenComparingInt(Ticket::getTicketNumber)
        );

        System.out.println("\n========== TASK 2: SORTED TICKETS ==========");
        sortedTickets.forEach(System.out::println);

        // TASK 3: PriorityQueue
        PriorityQueue<Ticket> queue =
                new PriorityQueue<>(
                        Comparator.comparingInt(Ticket::getPriority)
                                .reversed()
                                .thenComparing(Ticket::getCreationTime)
                                .thenComparingInt(Ticket::getTicketNumber)
                );

        queue.addAll(uniqueTickets);

        System.out.println("\n========== TASK 3: PRIORITY QUEUE ==========");

        while (!queue.isEmpty()) {
            System.out.println("Serving: " + queue.poll());
        }

        // TASK 4: HashMap and TreeMap
        Map<String, Integer> categoryCount = new HashMap<>();
        Map<String, Integer> userCount = new TreeMap<>();

        for (Ticket ticket : uniqueTickets) {

            categoryCount.put(
                    ticket.getCategory(),
                    categoryCount.getOrDefault(ticket.getCategory(), 0) + 1
            );

            userCount.put(
                    ticket.getUser(),
                    userCount.getOrDefault(ticket.getUser(), 0) + 1
            );
        }

        System.out.println("\n========== TASK 4: CATEGORY COUNT ==========");
        categoryCount.forEach((category, count) ->
                System.out.println(category + " : " + count));

        System.out.println("\n========== TASK 4: USER COUNT ==========");
        userCount.forEach((user, count) ->
                System.out.println(user + " : " + count));

        // TASK 5: Remove resolved tickets using Iterator
        List<Ticket> activeTickets =
                new ArrayList<>(uniqueTickets);

        Iterator<Ticket> iterator = activeTickets.iterator();

        while (iterator.hasNext()) {

            Ticket ticket = iterator.next();

            if (ticket.isResolved()) {
                iterator.remove();
            }
        }

        System.out.println("\n========== TASK 5: ACTIVE TICKETS ==========");
        activeTickets.forEach(System.out::println);

        System.out.println("\nRemaining tickets: " + activeTickets.size());
    }

    // CREATE 30 TEST TICKETS
    public static List<Ticket> createTickets() {

        List<Ticket> tickets = new ArrayList<>();

        LocalDateTime base = LocalDateTime.of(2026, 12, 28, 9, 0);

        tickets.add(new Ticket(101, "Ganga", "Login issue", 5, base.plusMinutes(1), "Technical", false));
        tickets.add(new Ticket(102, "Abi", "Payment failed", 4, base.plusMinutes(2), "Billing", false));
        tickets.add(new Ticket(103, "Sriram", "Password reset", 3, base.plusMinutes(3), "Account", true));
        tickets.add(new Ticket(104, "Ganga", "Login issue", 5, base.plusMinutes(5), "Technical", false));
        tickets.add(new Ticket(105, "Priya", "Network issue", 5, base.plusMinutes(6), "Network", false));
        tickets.add(new Ticket(106, "Arun", "Refund request", 2, base.plusMinutes(7), "Billing", true));
        tickets.add(new Ticket(107, "Abi", "App crash", 4, base.plusMinutes(8), "Technical", false));
        tickets.add(new Ticket(108, "Meena", "Account locked", 3, base.plusMinutes(9), "Account", false));
        tickets.add(new Ticket(109, "Sriram", "Password reset", 3, base.plusMinutes(10), "Account", false));
        tickets.add(new Ticket(110, "Karthik", "Slow internet", 2, base.plusMinutes(11), "Network", false));

        tickets.add(new Ticket(111, "Divya", "Payment failed", 5, base.plusMinutes(12), "Billing", false));
        tickets.add(new Ticket(112, "Arun", "Software bug", 4, base.plusMinutes(13), "Technical", true));
        tickets.add(new Ticket(113, "Nisha", "Login issue", 3, base.plusMinutes(14), "Technical", false));
        tickets.add(new Ticket(114, "Meena", "Account locked", 3, base.plusMinutes(15), "Account", false));
        tickets.add(new Ticket(115, "Rahul", "Server down", 5, base.plusMinutes(16), "Network", false));
        tickets.add(new Ticket(116, "Priya", "Refund request", 2, base.plusMinutes(17), "Billing", true));
        tickets.add(new Ticket(117, "Karthik", "Email not working", 4, base.plusMinutes(18), "Network", false));
        tickets.add(new Ticket(118, "Divya", "Profile update", 1, base.plusMinutes(19), "Account", false));
        tickets.add(new Ticket(119, "Rahul", "Server down", 5, base.plusMinutes(20), "Network", false));
        tickets.add(new Ticket(120, "Nisha", "App crash", 4, base.plusMinutes(21), "Technical", false));

        tickets.add(new Ticket(121, "Vikram", "Payment failed", 3, base.plusMinutes(22), "Billing", false));
        tickets.add(new Ticket(122, "Anu", "Password reset", 2, base.plusMinutes(23), "Account", true));
        tickets.add(new Ticket(123, "Vikram", "Payment failed", 3, base.plusMinutes(24), "Billing", false));
        tickets.add(new Ticket(124, "Anu", "Network issue", 5, base.plusMinutes(25), "Network", false));
        tickets.add(new Ticket(125, "Bala", "Printer issue", 1, base.plusMinutes(26), "Technical", false));
        tickets.add(new Ticket(126, "Bala", "Printer issue", 1, base.plusMinutes(27), "Technical", false));
        tickets.add(new Ticket(127, "Ravi", "Refund request", 4, base.plusMinutes(28), "Billing", false));
        tickets.add(new Ticket(128, "Ravi", "Software bug", 3, base.plusMinutes(29), "Technical", true));
        tickets.add(new Ticket(129, "Kavya", "Account locked", 5, base.plusMinutes(30), "Account", false));
        tickets.add(new Ticket(130, "Kavya", "Account locked", 5, base.plusMinutes(31), "Account", false));

        return tickets;
    }
}
