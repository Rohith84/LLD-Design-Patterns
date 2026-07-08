
public abstract class LevelOneSupport extends SupportHandler {
    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.BASIC;
    }

    @Override
    public void processTicket(Ticket ticket) {
        System.out.println(
                "Level One Support handled ticket id:" + ticket.getTicketId() + " Issue " + ticket.getDescription());
    }
}
