class Parent {
    Parent() {
        System.out.println("Parent constructor called.");
    }
    void display() {
        System.out.println("This is parent class method.");
    }
}
class Child extends Parent {
    Child() {
        super();
        System.out.println("Child constructor called.");
    }
    void show() {
        super.display();
        System.out.println("This is child class method.");
    }
    
}
public class jjjjk {
    public static void main(String args[]) {
        Child c = new Child();
        c.show();
    }
}