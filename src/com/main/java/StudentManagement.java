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


    Student(int id,String name,String surname,String course, String modules){
        this.id=id;
        this.name=name;
        this.surname=surname;
        this.course=course;
        this.modules=modules;
    }

    int menu=0;
    switch(menu){
        case 1: Add(); break;
        case 2: Delete(); break;
        case 3: Exit(); break;
        default:
            System.out.println("please put in the valid option!!");

    }
    public void Add(){
        if(){
         ;
        }
    }
    public void Delete(){}
    public void Exit(){}
    public void Update(){}
    public void ViewDetails(){}

    public void main(){

    }

    public int getMenu() {
        return menu;
    }
}
