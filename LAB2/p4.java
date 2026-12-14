package LAB2;

public class p4 {
   private static int count;  

   public p4(){
     count++;
   }  

   public static void main(String[] args)
   {
     p4 ob1 = new p4();
     p4 ob2 = new p4();  
     p4 ob3 = new p4();  
     p4 ob4 = new p4();  
     p4 ob5 = new p4(); 

     System.out.print("Total Number of Objects: " + p4.count);
   }
}
