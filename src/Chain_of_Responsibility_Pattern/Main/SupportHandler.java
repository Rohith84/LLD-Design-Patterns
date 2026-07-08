
public abstract class SupportHandler {
    protected SupportHandler nextHandler;
    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public void handleRequest(Ticket ticket) {
        if(canHandle(ticket)){
            processTicket(ticket);
        }
        else if (nextHandler!=null) {
            nextHandler.handleRequest(ticket);
        }
        else{
            System.out.println("No one can handle");
        }
    }   
    protected abstract boolean canHandle(Ticket ticket);
    protected abstract void processTicket (Ticket ticket);
}
