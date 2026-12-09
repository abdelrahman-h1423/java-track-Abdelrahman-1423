package hw1;
public class Task2{
public static void main(String[] data){

double price=149.99;
int quantity=3;
double discountPercent = 10;
double total=((1 - discountPercent / 100) * price * quantity);

System.out.println("Total Before Discount= " + price*quantity);
System.out.println("Discount Amount= " + quantity*price/discountPercent);
System.out.printf("Total After Discount= %.3f%n", total);
System.out.println("Total After Discount (whole number)=" + (int) total);
//-----------------------------------------------------------------------------
System.out.println("7 / 2 = " + (7 / 2));
System.out.println("7 / 2.0 = " + (7 / 2.0));
System.out.println("7 % 2 = " + (7 % 2));
/*devision int on int result is int so the fraction is ignored
devision int on float result is float so the fraction is conidered
the second operation is more accurate
 */

boolean expensive =total > 300 && quantity >= 3;
System.out.println("Is Expensive ? " +expensive);
}
}
