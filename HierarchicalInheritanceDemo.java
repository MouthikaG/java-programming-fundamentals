class Parent { void show(){System.out.println("Parent");} }
class Child1 extends Parent {}
class Child2 extends Parent {}

class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        new Child1().show();
        new Child2().show();
    }
}
