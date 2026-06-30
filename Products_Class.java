import java.time.LocalDateTime;

public class Products_Class {
     public static void main(String args[]) {
          Products obj = new Products();
          obj.id = 1;
          obj.name = "Laptop";
          obj.price = 10000;
          obj.category = "Electronics";
          obj.description = "Dell Laptop";
          obj.date = LocalDateTime.now();
          // obj.ProductDetails();

          Products obj1 = new Products();
          obj1.id = 2;
          obj1.name = "Mobile";
          obj1.price = 5000;
          obj1.category = "Electronics";
          obj1.description = "Samsung Mobile";
          obj1.date = LocalDateTime.now();
          // obj1.ProductDetails();

          Products obj2 = new Products();
          obj2.id = 3;
          obj2.name = "TV";
          obj2.price = 20000;
          obj2.category = "Electronics";
          obj2.description = "Samsung TV";
          obj2.date = LocalDateTime.now();
          // obj2.ProductDetails();




          System.out.println(obj);
          System.out.println(obj1);
          System.out.println(obj2);

     }

}
