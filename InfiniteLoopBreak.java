//INFINITE LOOP BREAK
//1
import java.util.Scanner; 
 
public class InfiniteLoopBreak { 
   public static void main(String[] args) { 
       Scanner sc = new Scanner(System.in); 
       int n;  
       for(;;) { 
           System.out.print("Enter 0 to stop, any other number to continue: "); 
           n = sc.nextInt(); 
 
           if(n == 0) { 
               break; 
           } 
       } 
 
       System.out.println("Loop Terminated."); 
       sc.close();
   } 

//2
{ 
       Scanner sc = new Scanner(System.in); 
       int n;  
       for(;;) { 
           System.out.print("Enter 0 to stop, any other number to continue: "); 
           n = sc.nextInt(); 
 
           if(n == 0) { 
               break; 
           } 
       } 
 
       System.out.println("Loop Terminated."); 
       sc.close();
   } 

//3
{ 
       Scanner sc = new Scanner(System.in); 
       int n;  
       for(;;) { 
           System.out.print("Enter 0 to stop, any other number to continue: "); 
           n = sc.nextInt(); 
 
           if(n == 0) { 
               break; 
           } 
       } 
 
       System.out.println("Loop Terminated.");
       sc.close(); 
   } 
} 