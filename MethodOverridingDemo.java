class Base {
    void show(){System.out.println("Base");}
}

class MethodOverridingDemo extends Base {
    void show(){System.out.println("Derived");}

    public static void main(String[] args){
        Base b = new MethodOverridingDemo();
        b.show();
    }
}
