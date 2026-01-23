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
  public String getRecipient(){
    return recipient;
  }
  public String getDescription(){
    return description;
  }
  public int getCost(){
    return cost;
  }
  public boolean isBought(){
    return bought;
  }
  public boolean isGiven(){
    return given;
  }
}