package IF;

import java.util.ArrayList;

public class fangan2 implements StudentManger {
     @Override 
    public void printStudentInfo(ArrayList<Student> students){
        for(int i=0;i<students.size();i++){
            Student s=students.get(i);
            System.out.println("姓名"+ s.getName());
             System.out.println("性别"+ s.getSex());
              System.out.println("分数"+ s.getSocer());
        }}
         @Override 
    public void printAvgScore(ArrayList<Student> students){
        double sum=0;
        double max=0;
        double min=100;
        for(int i=0;i<students.size();i++){
            Student s=students.get(i);
            sum+=s.getSocer();
            if(s.getSocer()>max){
                max=s.getSocer();
            }
            if(s.getSocer()<min){
                min=s.getSocer();
            }
            
        }
        System.out.println("班级平均分："+(sum+min+max)/(students.size()-2));
        System.out.println("班级最高分："+max );
        System.out.println("班级最低分："+min );
    }

    }

