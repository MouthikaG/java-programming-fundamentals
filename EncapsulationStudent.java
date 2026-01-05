class EncapsulationStudent {
    private int marks;

    public void setMarks(int m) {
        marks = m;
    }

    public int getMarks() {
        return marks;
    }

    public static void main(String[] args) {
        EncapsulationStudent s = new EncapsulationStudent();
        s.setMarks(90);
        System.out.println(s.getMarks());
    }
}
