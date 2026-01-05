class ThisKeywordDemo {
    int x;

    ThisKeywordDemo(int x){
        this.x = x;
    }

    public static void main(String[] args){
        System.out.println(new ThisKeywordDemo(10).x);
    }
}
