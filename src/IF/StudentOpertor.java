package IF;
import java.util.ArrayList;
public class StudentOpertor {
  static  private ArrayList<Student> students=new ArrayList<>();
    static {
        students.add(new Student("小明","男",100));
         students.add(new Student("小红","女",98));
          students.add(new Student("小七","男",88));
           students.add(new Student("小东","男",93));
    }
    private StudentManger manger=new fangan1();
    public void useStudent(){
        manger.printStudentInfo(students);
        manger.printAvgScore(students);
            
        

}
}