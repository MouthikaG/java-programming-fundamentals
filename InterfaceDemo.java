interface Test {
    void show();
}

class InterfaceDemo implements Test {
    public void show(){System.out.println("Interface");}

    public static void main(String[] args){
        new InterfaceDemo().show();
    }
}
