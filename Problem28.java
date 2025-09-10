import java.util.*;
public class Problem28 {
    static class Product { private int productId; private String name; private double price; Product(int id,String n,double p){productId=id;name=n;price=p;} public double getPrice(){return price;} public String getName(){return name;} public void setPrice(double p){price=p;} }
    static abstract class CartItem { abstract double calculateTotalPrice(); }
    static class Cart extends CartItem {
        private List<Product> products = new ArrayList<>();
        public void addProduct(Product p){ products.add(p); }
        public double calculateTotalPrice(){ double sum=0; for(Product p: products) sum += p.getPrice(); return sum; }
        public void applyDiscountToProduct(int index,double percent){
            if(index>=0 && index<products.size()){ Product p=products.get(index); p.setPrice(p.getPrice()*(1 - percent/100.0)); System.out.println("Applying " + (int)percent + "% discount to " + p.getName()); }
        }
    }
    public static void main(String[] args) {
        Product p1 = new Product(1,"Laptop",50000);
        Product p2 = new Product(2,"Mouse",500);
        Product p3 = new Product(3,"Keyboard",1200);
        Cart cart = new Cart();
        cart.addProduct(p1); cart.addProduct(p2); cart.addProduct(p3);
        cart.applyDiscountToProduct(0,10);
        System.out.println("Total Cart Price = " + (int)cart.calculateTotalPrice());
    }
}
