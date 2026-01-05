class MethodOverloadingDemo {
    void add(int a, int b){System.out.println(a+b);}
    void add(double a, double b){System.out.println(a+b);}

    public static void main(String[] args){
        MethodOverloadingDemo m = new MethodOverloadingDemo();
        m.add(2,3);
        m.add(2.5,3.5);
    }
}
