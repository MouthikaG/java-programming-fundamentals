class P {
    P(){System.out.println("Parent");}
}

class SuperKeywordConstructorDemo extends P {
    SuperKeywordConstructorDemo(){
        super();
        System.out.println("Child");
    }

    public static void main(String[] args){
        new SuperKeywordConstructorDemo();
    }
}
