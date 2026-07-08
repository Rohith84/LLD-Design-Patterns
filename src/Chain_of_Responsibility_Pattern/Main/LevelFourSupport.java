public abstract class LevelFourSupport extends SupportHandler {
    @Override
    protected boolean canHandle(Ticket ticket){
        return ticket.getIssueType()== IssueType.HIGH_PRIORITY;
    }
    @Override
    public void processTicket(Ticket ticket){
        System.out.println("Level Four Support handled ticket id:" + ticket.getTicketId()+" Issue " + ticket.getDescription());
    }
}
