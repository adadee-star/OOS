class Student {
    int id;
    String name;
    float stipend;

    Student(){
        this.id = 0;
        this.name = "";
        this.stipend = 0;
    }
Student(int id, String name, float stipend){
    this.id = id;
    this.name = name;
    this.stipend = stipend;

}

void displayDetails(){
        System.out.println(this.id + "" + this.name + "" + this.stipend);
    }

    public static void main(String args[]) {
        Student st1 = new Student();
        st1.displayDetails();
        Student st2 = new Student(45, "aashish", 0);
        st2.displayDetails();
        Student st3 = new Student(234, "cody", 1000000);
        st3.displayDetails();
    }
}