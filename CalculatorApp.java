import java.util.Scanner;

public class CalculatorApp{
     public static void main (String args[]){
        Scanner sc =new Scanner(System.in);

        double ans =0;
        double num1,num2;
        System.out.println("Enter two numbers:");
         num1=sc.nextDouble();
         num2=sc.nextDouble();

         System.out.println("Enter the operator :");
         char op=sc.next().charAt(0);
          switch (op) {
            case '+':
                ans=num1+num2;
                break;
            case '-':
              ans=num1-num2;
              break;
            case '*':
              ans=num1*num2;
              break;
            case '/':
            if(num2!=0)
            {
              ans=num1/num2;
            }else {
              System.out.println("Error division");
            
            }
              break;
            case '%':
            if(num2!=0){

            
              ans=num1%num2;
            }else {
              System.out.println("Error :Invalid Number");
            }
              break;  
          
            default:
                System.out.println("Invalid output");
          }
          System.out.println("The final result:");
          System.out.println(num1 +" " +op +" " +num2+" "+"="+ans);
          
          sc.close();




     }
    
}
