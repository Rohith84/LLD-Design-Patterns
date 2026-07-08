public abstract class LevelTwoSupport extends SupportHandler {
    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.TECHNICAL;
    }
    @Override
    public void processTicket(Ticket ticket) {
        System.out.println("Level Two Support handled ticket id:" + ticket.getTicketId() + " Issue " + ticket.getDescription());
    }

}
