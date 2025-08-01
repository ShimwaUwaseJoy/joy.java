class human{
private int age;
private String name;
public human ()
{
    age=12;
    name="joy";
}
public human(int a,String n){
    age=a; 
    name=n;
}
public int getAge() {
    return age;
}
public void setAge(int age) {
    this.age = age;
}
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}

public class kuku{
    public static void main(String[] args) {
        human obj=new human();
        human obj1=new human( 17 , "mutoni");
        System.out.println(obj.getName()+":"+obj.getAge());
        System.out.println(obj1.getName()+":"+obj1.getAge());
    }
}
}

