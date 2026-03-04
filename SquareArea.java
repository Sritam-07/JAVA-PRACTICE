import java.util.*;
class Square extends GeometryPeri{
    int input(){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the side of a square");
int s = sc.nextInt();
return s;
}
int CalculateArea(int s){
    int area = s*s;
    return area;
}
void display(int area,int perimeter){
    System.out.println("The area of square is : "+area);
    System.out.println("The perimetr of square is : "+perimeter);
}
}

class GeometryPeri {
    int peri(int s){
        int perimeter = 2*s;
        return perimeter;
    }

}

class SquareArea {
    public static void main(String[] args){
        Square ob = new Square();
        int s = ob.input();
        int area = ob.CalculateArea(s);
        int perimeter = ob.peri(s);
        ob.display(area,perimeter);
    }
    
}
