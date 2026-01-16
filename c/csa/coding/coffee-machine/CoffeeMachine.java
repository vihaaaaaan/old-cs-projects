public class CoffeeMachine {
  private String model;
  private int capacity;
  private int waterLevel;
  private int totalBrewed;
  private boolean on;
  private String error;
  public CoffeeMachine(String model,int capacity){
    this.model=model;
    this.capacity=capacity;
  }
}
