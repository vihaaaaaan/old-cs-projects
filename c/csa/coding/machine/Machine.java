public class Machine {

  private String model;
  private int serialNumber;
  private double temperature = 20.0;
  private int totalRunTime = 0;
  private boolean overheated;
  private String warranty;

  public Machine(String model, int serialNumber) {
    this.model = model;
    this.serialNumber = serialNumber;
  }

  public Machine(int serialNumber) {
    model = "Generic";
    this.serialNumber = serialNumber;
  }

  public String getModel() {
    return model;
  }

  public int getSerialNumber() {
    return serialNumber;
  }

  public int getTotalRunTime() {
    return totalRunTime;
  }

  public boolean isOverheated() {
    return overheated;
  }

  public String getWarranty() {
    return warranty;
  }

  public void setWarranty(String x) {
    warranty = x;
  }

  public void run(int x) {
    totalRunTime += x;
    temperature += (double) x / 10;
    if (temperature > 100) {
      overheated = true;
    }
  }

  public void coolDown(int x) {
    if ((temperature -= (double) x / 5) < 20) {
      temperature = 20.0;
    } else {
      temperature -= (double) x / 5;
    }
    if (temperature > 100) {
      overheated = true;
    }
  }
}
