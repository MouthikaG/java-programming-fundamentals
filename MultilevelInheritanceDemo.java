class A1 { void a(){System.out.println("A");} }
class B1 extends A1 { void b(){System.out.println("B");} }
class MultilevelInheritanceDemo extends B1 {
    public static void main(String[] args) {
        MultilevelInheritanceDemo obj = new MultilevelInheritanceDemo();
        obj.a(); obj.b();
    }
}
