public class Seventh{
  public static void main(String args[]){

    // msg msg=new msg();
    Thread t1=new Thread(()->msg.text1());
    Thread t2=new Thread(()->msg.text2());
    t1.start();
    t2.start();


  }
}

class msg{
  // Object obj1=new Object();
  // Object obj2=new Object();

    synchronized public static void text1(){
        
        System.out.println(" obj1 Lock is Acuired");
        try {
          System.out.println("Iam sanjeev");
          Thread.sleep(2000);
          
        } catch(Exception e) {
        }
        System.out.println("obj1  Lock is Released");
        
        
      

   } 

   public static void  text2(){
      synchronized (msg.class){
        System.out.println(" obj2 Lock is Acuired");
        try {
          System.out.println("Iam Sneha");
          Thread.sleep(2000);
          
        } catch(Exception e) {
        }
        System.out.println("obj2 Lock is Released");
        
      }

   } 
}