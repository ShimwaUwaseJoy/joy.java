class computer {
    public void playmusic()
    {
        System.out.println("music playing ...");
    }
            public String getmeapen(int cost)
            {
                if (cost >=10)
                return "pen";
                else
                return "nothing";
            }   
}
public class uwase {

    public static void main(String[] args) {
        computer obj=new computer();
        obj.playmusic();
        String str = obj.getmeapen(22);
        System.out.println(str);
    }
}
