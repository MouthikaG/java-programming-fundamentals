abstract class Shape {
    abstract void draw();
}

class AbstractClassDemo extends Shape {
    void draw(){System.out.println("Drawing");}

    public static void main(String[] args){
        new AbstractClassDemo().draw();
    }
}
