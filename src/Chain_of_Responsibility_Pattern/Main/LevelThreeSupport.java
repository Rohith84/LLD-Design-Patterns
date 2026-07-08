
public abstract class LevelThreeSupport extends SupportHandler {
    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.BILLING;
    }

    @Override
    public void processTicket(Ticket ticket) {
        System.out.println(
                "Level Three Support handled ticket id:" + ticket.getTicketId() + " Issue " + ticket.getDescription());
    }
}
