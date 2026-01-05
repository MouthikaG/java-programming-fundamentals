class StudentDetails {
    int id;
    String name;

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {
        StudentDetails s = new StudentDetails();
        s.id = 101;
        s.name = "Anu";
        s.display();
    }
}
