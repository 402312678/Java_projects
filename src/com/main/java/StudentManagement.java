import java.util.ArrayList;

public class StudentManagement {
    /*
    * get a name of the student
    * save,delete,update a student
    * 
    * */
    int id;
    String name;
    String surname;
    String course;
    String modules;

    ArrayList<String>student=new ArrayList<>();
    StudentManagement s=new StudentManagement();
    StudentManagement(int id,String name,String surname,String course, String modules){
        this.id=id;
        this.name=name;
        this.surname=surname;
        this.course=course;
        this.modules=modules;
    }

    private int getId() {return id;}
    public String getCourse() {return course;}
    public String getName(){return name;}

    public String getSurname() {return surname;}

    int menu=0;
    switch(menu){
        case 1: Add(); break;
        case 2: Delete(); break;
        case 3: Exit(); break;
        default:
            System.out.println("please put in the valid option!!");

    }
    public void Add(){
        if(student.isEmpty()){
            System.out.println("please add your details");;
        } else if (student.equals(student)) {
            System.out.println("Your details already exists please proceed.");
        }else {
            System.out.println("this student has no complete details please redo the steps carefully");
        }
    }
    public void Delete(){

        if (student==student){
            System.out.println("Student removed from the list");;
        }
    }
    public void Exit(){}
    public void Update(){}
    public void ViewDetails(){

    }

    public void main(){

    }

    public int getMenu() {
        return menu;
    }
}
