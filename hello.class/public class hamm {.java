public class suj{
    public static void main (String[]args){
        int num[]={1,2,3,8,4};
        int num1[]={5,6,7,9,4};
        int i,j;
        for(i=6;i>=0;i--){
            System.out.println("num[i]");
            for(j=7;j>=0;j--){
                System.out.println("num1[j]");
                int result = num[i]+num1[j];
                System.out.println("result");
            }
        }
    }