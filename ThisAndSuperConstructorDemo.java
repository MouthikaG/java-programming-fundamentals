class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {

    Child() {
        super(); // Calls Parent constructor
        System.out.println("Child Constructor");
    }
}

class Example {

    Example() {
        this(10); // Calls parameterized constructor
        System.out.println("Default Constructor");
    }

    Example(int x) {
        System.out.println("Parameterized Constructor: " + x);
    }
}

public class ThisAndSuperConstructorDemo {
    public static void main(String[] args) {

        System.out.println("---- super() demonstration ----");
        Child obj = new Child();

        System.out.println("\n---- this() demonstration ----");
        Example ex = new Example();
    }
}
