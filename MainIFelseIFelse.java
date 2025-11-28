import java.util.Scanner;

public class MainIFelseIFelse{
    public static void main(String[] args) {
    final double Rate_1=15.0,Rate_2=18.50,Rate_3=24.0,Rate_4=28.0;
    int first100=100,next100=100,next300=300;
    Scanner input=new Scanner(System.in);

    System.out.print("Enter the total units consumed: ");
    int units=input.nextInt();
    double amount=0;
     if(units <=100){
        amount=units*Rate_1;

     }else if(units <=200){
        int remaining = units - first100;
        amount=(first100*Rate_1)+(remaining*Rate_2);

     }else if(units <=500){
        int remaining = units - first100 - next100;
        amount=(first100*Rate_1)+(next100*Rate_2)+(remaining*Rate_3);

}else{
    int remaining=units-(first100+next100+next300);
    amount=(first100*Rate_1)+(next100*Rate_2)+(next300*Rate_3)+(remaining*Rate_4);
}
System.out.println("Total amount to be paid: "+amount);
}
}