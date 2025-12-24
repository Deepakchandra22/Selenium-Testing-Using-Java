package interfacetest;
class Area{
    int length;
    int breadth;
    int height;
Area(int length,int breadth,int height){
    this.length = length;
    this.breadth = breadth;
    this.height = height;
}
    public void getArea(){
       int  Area = length * breadth + height;
       System.out.println("Area : "+Area);
    }
}
class Size{
    int side;
    Size(int side1){
        this.side = side1;
    }
    public void getSize(){
        int size = side * side;
        System.out.println("size : "+size);
    }
}
    public class Shape{
        public static void main(String[] args){
            Area r = new Area(5, 13 ,6);
            Size s = new Size(6);
            r.getArea();
            s.getSize();
    }
}

