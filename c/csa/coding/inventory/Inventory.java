import com.gigamonkeys.bhs.assignments.reference.Product;
import java.io.*;
import java.util.*;

public class Inventory {

  private File csv;

  public Inventory(String a) {
    csv = new File(a);
  }

  public Product parseRow(String[] row) {
    Product a = new Product(
      row[0],
      Integer.parseInt(row[1]),
      Double.parseDouble(row[2]),
      Integer.parseInt(row[3])
    );
    return a;
  }

  public ArrayList<Product> products() throws IOException {
    ArrayList<Product> list = new ArrayList<>();
    Scanner s = new Scanner(csv);
    s.nextLine();
    while (s.hasNextLine()) {
      list.add(parseRow(s.nextLine().split(",")));
    }
    return list;
  }

  public int skus() throws IOException {
    int count = 0;
    Scanner s = new Scanner(csv);
    s.nextLine();
    while (s.hasNextLine()) {
      s.nextLine();
      count++;
    }
    return count;
  }

  public Product mostExpensiveProduct() throws IOException {
    double mostExpensive = 0.0;
    int indexExpensive = -1;
    ArrayList<Product> b = products();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).price() > mostExpensive) {
        mostExpensive = b.get(i).price();
        indexExpensive = i;
      }
    }
    return b.get(indexExpensive);
  }

  public Product oldest() throws IOException {
    int oldest = 2027;
    int indexOldest = -1;
    ArrayList<Product> b = products();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).year() < oldest) {
        oldest = b.get(i).year();
        indexOldest = i;
      }
    }
    return b.get(indexOldest);
  }

  public Product longestName() throws IOException {
    int longest = 0;
    int indexLong = -1;
    ArrayList<Product> b = products();
    for (int i = 0; i < b.size(); i++) {
      if (b.get(i).name().length() > longest) {
        longest = b.get(i).name().length();
        indexLong = i;
      }
    }
    return b.get(indexLong);
  }

  public double inventoryValue() throws IOException {
    double count = 0.0;
    ArrayList<Product> b = products();
    for (int i = 0; i < b.size(); i++) {
      count += (b.get(i).price() * b.get(i).inStock());
    }
    return count;
  }

  public double averagePrice() throws IOException {
    double count = 0.0;
    double total = 0.0;
    ArrayList<Product> b = products();
    for (int i = 0; i < b.size(); i++) {
      total += b.get(i).price();
      count ++;
    }
    return total/count;
  }

  public ArrayList<Product> productVersions(String name) throws IOException{
    ArrayList<Product> b = products();
    ArrayList<Product> a = new ArrayList<>();
    for(int i = 0; i<b.size(); i++){
      if(b.get(i).name().substring(0,name.length() ).equals(name)){
        a.add(b.get(i));
      }
    }
    return a;
  }
}
