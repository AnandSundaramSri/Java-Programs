class A{
    void display(){
        System.out.println("Base Class");
    }
}
class B extends A{
    void show(){
        System.out.println("Sub Class");
    }
}

public class SingleINH
 {
    public static void main(String []args){
        B b = new B();
        b.display();
        b.show();

    }
}
