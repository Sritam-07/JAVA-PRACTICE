class Cellphone{
    public void ring(){
        System.out.println("Ringing.....");
    }
    public void vibrate(){
        System.out.println("Vibrating.....");
    }
    public void callFriend(){
        System.out.println("Calling friend....");
    }

}
public class Cellphonefunc {
    public static void main(String[] args){
        Cellphone ob = new Cellphone();
        ob.ring();
        ob.vibrate();
        ob.callFriend();

    }
    
}
