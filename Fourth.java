public class Fourth{
  public static void main(String args[]){

    msg msg=new msg();
    Thread t1=new Thread(()->msg.text1());
    Thread t2=new Thread(()->msg.text2());
    t1.start();
    t2.start();


  }
}

class msg{
    //Constume locks
  Object obj1=new Object();
  Object obj2=new Object();

   public void text1(){
      synchronized(obj1){
        System.out.println(" obj1 Lock is Acuired");
        try {
          System.out.println("Iam sanjeev");
          Thread.sleep(2000);
          
        } catch(Exception e) {
        }
        System.out.println("obj1  Lock is Released");
        
        
      }

   } 

   public void text2(){
      synchronized(obj2){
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