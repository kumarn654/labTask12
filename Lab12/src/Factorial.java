import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Factorial factorial = new Factorial();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        String input = sc.nextLine();
        int product = 1;

        try{

            // check string is empty or null
            if(input.length() ==0 || input == null){
                throw new NullPointerException("String is Empty or Null");

            }

            // check the validity
            int num=0;
            try{
                num = Integer.parseInt(input);

            }catch(NumberFormatException e){
                throw new NumberFormatException("Error");
            }

            //check negative number

            if(num < 0){
                throw new IllegalAccessException("Factorial cannot be taken of negative number");
            }

            // check if is out of range or not
            if(num > 12){
                throw new ArithmeticException("Out of range");
            }

            // calculate the factorial

            for(int i=num;i>=1;i--){
                product *=i;
            }
            System.out.println("Factorial :"+product);
        }catch(NullPointerException e){
            System.out.println(e.getMessage());
        }catch (IllegalAccessException e){
            System.out.println(e.getMessage());

        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }


    }
}