public class CoffeeMachine{
  private String model;
  private int capacity;
  private int waterLevel;
  private int totalBrewed;
  private boolean on;
  private String error;
  public CoffeeMachine(String model, int capacity){
    this.model=model;
    this.capacity=capacity;
  }
  public String getModel(){
    return model;
  }
  public int getCapacity (){
    return capacity;
  }
  public int getWaterLevel(){
    return waterLevel;
  }
  public int getTotalBrewed(){
    return totalBrewed;
  }
  public boolean isOn(){
    return on;
  }
  public String getError(){
    return error;
  }
  public void pressPowerButton(){
    if(on){
      on = false;
    }else{
      on = true;
    }
  }
  public void addWater(int x){
    if(waterLevel+x<=capacity){
      waterLevel+=add;
    }
    else{
      waterLevel=capacity;
      error= "You have a puddle on the counter now.";
    }
  }

}