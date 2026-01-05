class ConstructorOverloadingDemo {
    ConstructorOverloadingDemo() {
        System.out.println("No args");
    }

    ConstructorOverloadingDemo(int x) {
        System.out.println("Value: " + x);
    }

    public static void main(String[] args) {
        new ConstructorOverloadingDemo();
        new ConstructorOverloadingDemo(5);
    }
}
