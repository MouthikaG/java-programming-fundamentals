interface A2 { void a(); }
interface B2 { void b(); }

class HybridInheritanceSimulation implements A2, B2 {
    public void a(){System.out.println("A");}
    public void b(){System.out.println("B");}

    public static void main(String[] args) {
        HybridInheritanceSimulation h = new HybridInheritanceSimulation();
        h.a(); h.b();
    }
}
