public class Multithreading extends Thread{
    public static void main(String args[]){
        evenPrint a = new evenPrint();
   oddPrint o = new oddPrint();

   o.start();
   try{
    o.join();
   }catch(InterruptedException e){
    e.printStackTrace();
   }

    a.start();
   try{
    a.join();
   }catch(InterruptedException e){
    e.printStackTrace();
   }
    }
   


}

 class evenPrint extends Thread{
    public void run(){
        System.out.println("Even numbers are:");
        for(int i = 0;i<10;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }

    }
        
    }

    class oddPrint extends Thread{
       public void run(){
            System.out.println("Odd numbers are:");
             for(int i = 0;i<10;i++){
             if((i%2)!=0){
            System.out.println(i);
        }
        }
       
    }
}
