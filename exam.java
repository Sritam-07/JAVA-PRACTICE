public class exam {
    int length , breadth;
    public void Input(int l , int b ){
        length = l;
        breadth = b;

    }
    public void Area(){
        int area = length * breadth;
        System.out.println("Area is" + area);
    }

     public void Perimeter(){
        int area = 2*(length + breadth);
        System.out.println("Perimeter is" + area);
    }

    public static void main(String[] args){
        exam e= new exam();
        e.Input(5, 10);
        e.Area();
        e.Perimeter();

        exam e1= new exam();
        e1.Input(10, 20);
        e1.Area();
        e1.Perimeter();

        
    }
}
