package Day05;
import java.util.Scanner;
public class ShoppingBill {
    static boolean isValidInput(double productPrice,int productQuantity){
        return productPrice>0 && productQuantity>0;
    }
    static double calculateTotal(double price,int quantity){
        return price*quantity;
    }
    static double calculateDiscount(double total){
        if(total>=10000){
            return total*0.20;
        }
        else if(total>=5000){
            return total*0.10;
        }
        else if(total>=2000){
            return total*0.05;
        }
        else{
            return 0;
        }
    }
    static double calculatefinalBill(double totalprice,double discount){
        return totalprice-discount;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Product Name :");
        String productname=sc.nextLine();
        System.out.println("Enter Price of the Product :");
        double price=sc.nextDouble();
        System.out.println("Enter the Quantity of the Product :");
        int quantity=sc.nextInt();
        if(isValidInput(price,quantity)){
            double totalprice=calculateTotal(price, quantity);
            double discount=calculateDiscount(totalprice);
            double finalbill=calculatefinalBill(totalprice, discount);
            System.out.println("----Shopping Bill----");
            System.out.println("Product Name  :"+productname);
            System.out.println("Product Price :"+price);
            System.out.println("Quantity      :"+quantity);
            System.out.println("Total Amount  :"+totalprice);
            System.out.println("Discount      :"+discount);
            System.out.println("Final Bill    :"+finalbill);
            System.out.println("----------------------");
        }
        else{
            System.out.println("Invalid Input ");
        }
        sc.close();
    }
}
