class mobile {
    String brand;
    int price;
    static String name;
    public void show()
    {
        System.out.println(brand +":" +price + ":" +name);
    }
}
public class goo{
    public static void main(String[] args)
    {
   
        mobile obj1=new mobile();
        obj1.brand="samsung";
        obj1.price=1000;
        obj1.name="smart phone";
           mobile obj2=new mobile();
        obj2.brand="i phone";
        obj2.price=500;
        obj2.name="smart phone";
        obj1.show();
        obj2.show();


    }
}