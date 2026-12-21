public class FaultTicket implements Comparable<FaultTicket> {
    static int sayac = 0;
    int ticketNo = ++sayac;
    String neighborhood;
    int priority;

    public FaultTicket(String neighborhood, int priority) {
        this.neighborhood = neighborhood;
        this.priority = priority;
    }

    public int compareTo(FaultTicket other) {
        if (priority == other.priority)
            return ticketNo - other.ticketNo;
        return priority - other.priority;
    }
}
