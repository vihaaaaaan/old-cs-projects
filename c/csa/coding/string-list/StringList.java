public class StringList{
  private String[] strings;
  private int size;
  public StringList (int size){
    strings=new String[size];
  }
  public StringList(){
    strings=new String[10];
  }
  public int size(){
    return size;
  }
  public void add(String a){
    strings[size]=a;
    size++;
  }

}