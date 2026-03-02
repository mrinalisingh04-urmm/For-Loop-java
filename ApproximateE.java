//APPROXIMATE e(EULER'S CONSTANT)
//1
public class ApproximateE { 
   public static void main(String[] args) { 
       int n = 10; 
       double e = 1.0; 
       double fact = 1.0; 
 
       for(int i = 1; i <= n; i++) { 
           fact *= i; 
           e += 1.0 / fact; 
       } 
 
       System.out.println("e: " + e); 
   } 

//2
{ 
       int n = 10; 
       double e = 1.0; 
       double fact = 1.0; 
 
       for(int i = 1; i <= n; i++) { 
           fact *= i; 
           e += 1.0 / fact; 
       } 
 
       System.out.println("e: " + e); 
   } 

//3
{ 
       int n = 10; 
       double e = 1.0; 
       double fact = 1.0; 
 
       for(int i = 1; i <= n; i++) { 
           fact *= i; 
           e += 1.0 / fact; 
       } 
 
       System.out.println("e: " + e); 
   } 
} 