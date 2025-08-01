class human {
    private int age =16;
    private String name ="joy";
    


    public int getAge() {
        return age;
    }
    public void setAge(int age,human obj) {
        human obj1=obj;
        obj1.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    }
public class gugu{
    public static void main(String[] args) {
        human obj =new human();
        System.out.println(obj.getName()+":"+obj.getAge());
    }


}
