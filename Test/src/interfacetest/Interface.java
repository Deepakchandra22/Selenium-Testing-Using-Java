package interfacetest;

interface calculator1{
    int sum(int a, int b);
    int sub(int num1,int num2);
}
interface calculator2{
    int mul(int num1,int num2);
    int div(int num1,int num2);
}
class Arthematic implements calculator1,calculator2{
    public int sum(int a,int b){
        return a+b;
    }
    public int sub(int num1,int num2)
    {
        return num1-num2;
    }
    public int mul(int num1,int num2)
    {
    return num1*num2;    
    }
    public int div(int num1,int num2)
    {
        return num1/num2;
    }
}
    public class Interface{
        public static void main(String[] args){
            Arthematic ar = new Arthematic();
            int sum = ar.sum(5,6);
            int sub = ar.sub(30, 60);
            System.out.println("Sum of two numbers "+sum +sub);
            System.out.println("Multiple and Division of two numbers "+sum +sub);
            
        }
    }
