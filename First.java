// This is the Problem of race condidtion it occurs when tow or more thread shares the same resource
public class First{
    public static void main(String args[]) {
        Counter counter=new Counter();

        Thread t1=new Thread(()->{
            try {
            System.out.println("T1 is Stared");
            counter.count();
            Thread.sleep(2000);
            System.out.println("T1 is exit");
                
            } catch (Exception e) {
            }
            

        });
        Thread t2=new Thread(()->{
            try {
            System.out.println("T2 is Stared");
            counter.count();
            Thread.sleep(2000);
            System.out.println("T2 is Exit");
                
            } catch (Exception e) {
            }
           

        });

        t1.start();
        t2.start();



    }
}

 class Counter{
    public int count=0;
    public void count(){
        count++;
    }


}