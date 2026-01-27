public class Machine{
  private String model;
  private int serialNumber;
  private double temperature= 20.0;
  private int totalRunTime=0;
  private boolean overheated;
  private String warranty;
  public Machine(String model,int serialNumber){
    this.model=model;
    this.serialNumber=serialNumber;
  }
  public Machine (int serialNumber){
    model="Gerneric";
    this.serialNumber=serialNumber;
  }
  public String getModel(){
    return model;
  }
  public 
}