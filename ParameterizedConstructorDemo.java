class ParameterizedConstructorDemo {
    ParameterizedConstructorDemo(int x) {
        System.out.println("Value: " + x);
    }

    public static void main(String[] args) {
        new ParameterizedConstructorDemo(10);
    }
}
