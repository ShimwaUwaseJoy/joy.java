class D{
    public D (){
System.out.println("object created");
    }
    public void show(){
        System.out.println("in D show");
    }
}
public class koko{
    public static void main(String[] args) {
        D obj=new D();
        obj.show();
    }
}
