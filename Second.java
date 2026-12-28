public class Second{
    public static void main(String arga[]){

 Counter counter=new Counter();

        Thread t1=new Thread(()->{
          counter.count();
            
            

        });
        Thread t2=new Thread(()->{
            counter.count();
    });

        t1.start();
        t2.start();



    }
}

 class Counter{
    public int count=0;
    //lock is applied at object level
   synchronized   void count(){
    try {
            System.out.println("T1 is Stared");
             Thread.sleep(2000);
            count++;
           
            System.out.println("T1 is exit");
                
            } catch (Exception e) {
            }
       
    }


}