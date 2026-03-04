public class Exception {
    public static void main(String[] args){
      try{ 
        System.out.println(100/0);
        System.out.println(100/2);
        System.out.println(400);
        System.out.println(200);
      }
      catch(ArithmeticException e){
        System.out.println("Somenthing by zero is not possible");
        System.out.println(e);


      }
      finally{
        System.out.println("Program closed");
      }
    }    
}
