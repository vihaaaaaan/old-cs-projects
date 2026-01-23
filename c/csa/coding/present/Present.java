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
  public void setBought(boolean bought1){
    bought=bought1;
  }
  public void setGiven(boolean given1){
    given= given1;
  }
  public boolean isMoreExpensiveThan (Present present){
    return present.getCost()<cost;
  }
  public Present forNewRecipient (String name){
    Present name = new Present(name, present.getDescription(),present.getCost());
  }
}