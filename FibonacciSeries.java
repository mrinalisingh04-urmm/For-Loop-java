//FIBONACCI SERIES
//1
public class FibonacciSeries { 
   public static void main(String[] args) { 
       int n = 10; 
       int t1 = 0, t2 = 1; 
 
       System.out.print(t1 + " " + t2 + " "); 
 
       for(int i = 3; i <= n; i++) { 
           int next = t1 + t2; 
           System.out.print(next + " "); 
           t1 = t2; 
           t2 = next; 
       } 
   } 

//2
{ 
       int n = 10; 
       int t1 = 0, t2 = 1; 
 
       System.out.print(t1 + " " + t2 + " "); 
 
       for(int i = 3; i <= n; i++) { 
           int next = t1 + t2; 
           System.out.print(next + " "); 
           t1 = t2; 
           t2 = next; 
       } 
   } 

//3
{ 
       int n = 10; 
       int t1 = 0, t2 = 1; 
 
       System.out.print(t1 + " " + t2 + " "); 
 
       for(int i = 3; i <= n; i++) { 
           int next = t1 + t2; 
           System.out.print(next + " "); 
           t1 = t2; 
           t2 = next; 
       } 
   } 
}  