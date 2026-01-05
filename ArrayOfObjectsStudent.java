class Student {
    int id;
    Student(int id){this.id=id;}
}

class ArrayOfObjectsStudent {
    public static void main(String[] args){
        Student[] s = {new Student(1), new Student(2)};
        for(Student st:s)
            System.out.println(st.id);
    }
}
