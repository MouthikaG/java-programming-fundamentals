class CopyConstructorSimulation {
    int x;

    CopyConstructorSimulation(int x) {
        this.x = x;
    }

    CopyConstructorSimulation(CopyConstructorSimulation obj) {
        this.x = obj.x;
    }

    public static void main(String[] args) {
        CopyConstructorSimulation a = new CopyConstructorSimulation(10);
        CopyConstructorSimulation b = new CopyConstructorSimulation(a);
        System.out.println(b.x);
    }
}
