public class Present{
  private String recipient;
  private String description;
  private int cost;
  private boolean bought;
  private boolean given;
  public Present (String recipient, String description, int cost){
    this.recipient=recipient;
    this.description=description;
    this.cost=cost;
    bought=false;
    given=false;
  }
}