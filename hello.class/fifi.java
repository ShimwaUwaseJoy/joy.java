class tickets{
    String name;
static{
 int price=1000;
int    qrcode=02004;
    System.out.println("in static block");
}
public void show(){
    System.out.println("name");
}
    public static void show2(tickets tc){
System.out.println("price"+":"+"qrcode");
}
}
public class fifi{
    public static void main(String[] args) {
        tickets tc1=new tickets();
        tc1.name=("uwase honoline");
        tickets tc2=new tickets();
        tc2.name=("uwase alice");
        tc1.show();
        tc2.show();
         tickets.show2(tc2);
    }
}
