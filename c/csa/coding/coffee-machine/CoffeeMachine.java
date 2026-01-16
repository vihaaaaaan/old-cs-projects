public class CoffeeMachine {

  private String model;
  private int capacity;
  private int waterLevel;
  private int totalBrewed;
  private boolean on;
  private String error;

  public CoffeeMachine(String model, int capacity) {
    this.model = model;
    this.capacity = capacity;
  }

  public String getModel() {
    return model;
  }

  public int getCapacity() {
    return capacity;
  }

  public int getWaterLevel() {
    return waterLevel;
  }

  public int getTotalBrewed() {
    return totalBrewed;
  }

  public boolean isOn() {
    return on;
  }

  public String getError() {
    return error;
  }

  public void pressPowerButton() {
    if (!on) {
      on = true;
    }else{
      on = false;
    }
  }

  public void addWater(int x) {
    if (waterLevel + x > capacity) {
      waterLevel = capacity;
      error = "You have a puddle on the counter now.";
    } else {
      waterLevel += x;
    }
  }

  public void brew(int x) {
    if(!on){
      error="Can't brew when machine is off";
    }else{
    if (x > waterLevel) {
      totalBrewed += waterLevel;
      waterLevel = 0;
      error = "Out of water.";
    } else {
      totalBrewed += x;
      waterLevel -= x;
    }
    }
  }

  public void brew() {
    brew(250);
  }

  public void clearError() {
    error = null;
  }

  public String toString() {
    if (error == null) {
      return (
        "[" +
        model +
        "] water level: " +
        waterLevel +
        "ml" +
        "; total brewed: " +
        totalBrewed +
        "ml"
      );
    } else {
      return (
        "[" +
        model +
        "] water level: " +
        waterLevel +
        "ml" +
        "; total brewed: " +
        totalBrewed +
        "ml" +
        "; error: " +
        error
      );
    }
  }
}
