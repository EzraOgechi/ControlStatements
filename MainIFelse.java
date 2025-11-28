import java.util.Scanner;

public class MainIFelse{
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        final double Rate_1=15.0,Rate_2=18.50;
        System.out.print("Enter Units Consumed: ");
        int units=input.nextInt();
        double amount=0;
        if(units<=100){
            amount=units*Rate_1;
          
        }else{
            int remaining=units-100;
            amount=(100*Rate_1)+(remaining *Rate_2);
        }
        System.out.println("Bill Amount: Ksh " + amount);
     
    }
    
}