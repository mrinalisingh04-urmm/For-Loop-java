//SPY NUMBER
//1
public class SpyNumber { 
   public static void main(String[] args) { 
       int n = 1124; 
       int sum = 0, product = 1; 
       int temp = n; 
 
       for(; temp != 0; temp /= 10) { 
           int d = temp % 10; 
           sum += d; 
           product *= d; 
       } 
 
       if(sum == product) 
           System.out.println("Spy Number"); 
       else 
           System.out.println("Not Spy Number"); 
   } 

//2
{ 
       int n = 1124; 
       int sum = 0, product = 1; 
       int temp = n; 
 
       for(; temp != 0; temp /= 10) { 
           int d = temp % 10; 
           sum += d; 
           product *= d; 
       } 
 
       if(sum == product) 
           System.out.println("Spy Number"); 
       else 
           System.out.println("Not Spy Number"); 
   } 

//3
{ 
       int n = 1124; 
       int sum = 0, product = 1; 
       int temp = n; 
 
       for(; temp != 0; temp /= 10) { 
           int d = temp % 10; 
           sum += d; 
           product *= d; 
       } 
 
       if(sum == product) 
           System.out.println("Spy Number"); 
       else 
           System.out.println("Not Spy Number"); 
   } 
}