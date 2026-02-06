import java.util.Scanner;
public class SmartBillingSystem {
    static void main (String []args){
        Scanner sc=new Scanner(System.in);
        double tam;
        float ds;
        System.out.print("enter the amount: ");
        int  am=sc.nextInt();
        System.out.print("enter the quantity:" );
        int q=sc.nextInt();
        float tx=(am*q)*0.18f;
        if(am<2000){
            tam=(am*q)+tx;
            System.out.println( "the total ammount:"+tam);
        }
        else if (am>=2000&&am<5000) {
            ds=(am*q)*.05f;
            tam=(am*q)+tx-ds;
            System.out.println( "the total ammount:"+tam);
        }
        else if(am>=5000) {
            ds=(am*q)*.1f;
            tam=(am*q)+tx-ds;
            System.out.println( "the total ammount:"+tam);
        }
    }
}
