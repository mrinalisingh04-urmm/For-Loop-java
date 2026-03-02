//AUTOMORPHIC NUMBER
//1
public class AutomorphicNumber { 
   public static void main(String[] args) { 
       int n = 25; 
       long sq = (long)n * n; 
       int temp = n; 
       boolean match = true; 
 
       for(; temp > 0; temp /= 10, sq /= 10) { 
           if(temp % 10 != sq % 10) { 
               match = false; 
               break; 
           } 
       } 
 
       if(match) 
           System.out.println("Automorphic"); 
       else 
           System.out.println("Not Automorphic"); 
   } 

//2
{ 
       int n = 25; 
       long sq = (long)n * n; 
       int temp = n; 
       boolean match = true; 
 
       for(; temp > 0; temp /= 10, sq /= 10) { 
           if(temp % 10 != sq % 10) { 
               match = false; 
               break; 
           } 
       } 
 
       if(match) 
           System.out.println("Automorphic"); 
       else 
           System.out.println("Not Automorphic"); 
   } 

//3
{ 
       int n = 25; 
       long sq = (long)n * n; 
       int temp = n; 
       boolean match = true; 
 
       for(; temp > 0; temp /= 10, sq /= 10) { 
           if(temp % 10 != sq % 10) { 
               match = false; 
               break; 
           } 
       } 
 
       if(match) 
           System.out.println("Automorphic"); 
       else 
           System.out.println("Not Automorphic"); 
   } 
}