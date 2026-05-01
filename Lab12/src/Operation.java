import java.util.Scanner;

public class Operation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1:");
        String num1 = sc.nextLine();
        System.out.println("Enter the number 2:");
        String num2 = sc.nextLine();
        System.out.println("Enter the operation :");
        String operation = sc.nextLine();
        try{

            // check either input is null or empty

            if(num1 == null || num2 == null || num1.length() == 0 || num2.length()==0 ){
                throw new NullPointerException("String is Empty or Null");
            }

            // check validity
            double input1;
            double input2;
            try{


                input1 = Double.parseDouble(num1);
                input2 = Double.parseDouble(num2);
            }catch (NumberFormatException e){
                throw new NumberFormatException("Error");
            }

            // check division by zero
            if(operation.equalsIgnoreCase("/")){
                if(input2 == 0){
                    throw new ArithmeticException("Cannot be divided by zero");
            }


            }

            // calculations
            if(operation.equalsIgnoreCase("+")){
                double addition  = input1 + input2;
                System.out.println("Addition :"+addition);
            } else if (operation.equalsIgnoreCase("-")) {
                double subtraction = input1 - input2;
                System.out.println("Subtraction :"+subtraction);
            } else if (operation.equalsIgnoreCase("*")) {
                double multiply = input1 * input2;
                System.out.println("Multiply :"+multiply);
            }else if(operation.equalsIgnoreCase("/")){
                double division = input1 / input2;
                System.out.println("Division :"+division);
            }
            else{
                System.out.println("Invalid Operation");
            }
        }catch(NullPointerException e){
            System.out.println(e.getMessage());
        }catch(NumberFormatException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }

    }
}
