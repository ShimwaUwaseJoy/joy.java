class kuku{
    public kuku ()
    {
        super();
        System.out.println("in kuku");
    }
        public kuku(int n){
            super();
            System.out.println("in kuku int");
    }
    }
class nunu extends kuku{
    public nunu(){
        System.out.println("in nunu");
    }
        public nunu (int n ){
        this();
            System.out.println("in nunu int");
    }
}
public class nunj{
    public static void main(String[] args) {
        nunu obj=new nunu( 5);
    }
}

