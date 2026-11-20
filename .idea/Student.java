public class Student{
    private String name;
    private int grade;
    public Student(String name, int grade){
        this.name = name;
        if(grade >=1 && grade <=5){
            this.grade = grade;
        }else{
            System.out.println("oшибка");
            this.grade =1;
        }
    }
    public boolean isExcellent(){
        return this.grade ==5;
    }
    @Override
    public String toString(){
        return name + ": "+ grade;
    }
    public static void main(String[] args){
        Student student1 = new Student("Аня",5);
        Student student2 = new Student("ваня",4);
        Student student3 = new Student("саня",3);
        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);
    }
}