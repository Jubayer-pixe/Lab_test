import java.time.LocalDateTime;

public class Products {
     public int id;
     public String name;
     public double price;
     public String category;
     public String description;
     public LocalDateTime date;

     // public void ProductDetails() {
     // System.out.println("Id: " + id);
     // System.out.println("Name: " + name);
     // System.out.println("Price: " + price);
     // System.out.println("Category: " + category);
     // System.out.println("Description: " + description);
     // System.out.println("Date: " + date);
     // }

     @Override
     public String toString() {
          return "Products [\n id=" + id + ",\n name=" + name + ", \n price=" + price + ",\n category=" + category
                    + ",\n description=" + description + ",\n date=" + date + "]";
     }

}
