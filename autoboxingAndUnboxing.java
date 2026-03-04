public class autoboxingAndUnboxing {
    public static void main(String args[]){
        //unboxing - converting an wrapper class value to primitive class value
        Integer a = 10;
        int b = a;
        System.out.println(b); 
        //autoboxing - converting primitive class value to wrapper class value
        int c = 20;
        Integer d = Integer.valueOf(c);
        System.out.println(d);
    }
}
