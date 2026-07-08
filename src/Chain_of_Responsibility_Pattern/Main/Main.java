public class Main {
    public static void main(String[] args) {
        SupportHandler levelOneSupport = new LevelOneSupport() {};
        SupportHandler levelTwoSupport = new LevelTwoSupport() {};
        SupportHandler levelThreeSupport = new LevelThreeSupport() {};
        SupportHandler levelFourSupport = new LevelFourSupport() {};
        
        levelOneSupport.setNextHandler(levelTwoSupport);
        levelTwoSupport.setNextHandler(levelThreeSupport);
        levelThreeSupport.setNextHandler(levelFourSupport);
        
        Ticket ticket1=new Ticket(101, IssueType.BASIC, "Basic issue");
        Ticket ticket2=new Ticket(102, IssueType.TECHNICAL, "Technical issue");
        Ticket ticket3=new Ticket(103, IssueType.BILLING, "Billing issue");
        Ticket ticket4=new Ticket(104, IssueType.HIGH_PRIORITY, "High priority issue");
        
        levelOneSupport.handleRequest(ticket1);
        levelOneSupport.handleRequest(ticket2);
        levelOneSupport.handleRequest(ticket3);
        levelOneSupport.handleRequest(ticket4);
    }
}   
