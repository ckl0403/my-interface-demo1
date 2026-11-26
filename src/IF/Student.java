package IF;

public class Student {
    private String name;
    private String sex;
    private double socer;
    public  Student(){}
    public  Student(String name,String sex,double socer){
        this.name=name;
        this.sex=sex;
        this.socer=socer;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
     public String getSex(){
        return sex;
    }
     public void setSex(String sex){
        this.sex=sex;
    }
     public double getSocer(){
        return socer;
    }
     public void setSocer(double socer){
        this.socer=socer;
    }

}
