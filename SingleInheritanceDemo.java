class A {
    void show() {
        System.out.println("Parent");
    }
}

class SingleInheritanceDemo extends A {
    public static void main(String[] args) {
        new SingleInheritanceDemo().show();
    }
}
