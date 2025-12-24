package constructors;
class Student{
    int id;
    String name;
    float fees;
  public   Student(int i,String n,float f){
       this.id = i;
       this.name = n;
       this.fees = f;
    }
      public  void display(){
       System.out.println(id+" "+name+" "+fees);
    }
}
 public class StudentTest{
        public static void main(String[] args) {
            Student s1 = new Student(1551,"john",15000f);
            Student s2 = new Student(6300,"deon",152000f);
           s1.display();
           s2.display();
        }
       
    }

