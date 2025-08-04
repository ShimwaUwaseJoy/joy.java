class calculator{
    public int add (int n1, int n2){
return n1+n2;
}
public int sub (int n1, int n2){
    return n1-n2;
}
public int multi (int n1,int n2){
    return n1*n2;
} 
}
public class myproj{
    public static void main(String[] args) {
       ADVcalc obj =new ADVcalc();
        int r1=obj.add(3,8);
        int r2 =obj.sub(9,9);

            int r3 =obj.multi(6,8);
        double r4=obj.pow(6,8);
System.out.println(r1+":"+r2+":"+r3+":"+r4);
    }     
    }

