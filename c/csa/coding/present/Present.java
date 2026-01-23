public class Present{
  private String recipient;
  private String description;
  private int cost;
  private boolean bought;
  private boolean given;
  public Present (String recipient, String description, int cost, boolean bought, boolean given){
    this.recipient=recipient;
    this.description=description;
    this.cost=cost;
    this.bought=bought;
    this.given=given;
  }
}