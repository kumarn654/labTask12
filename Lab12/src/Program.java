

public class Program {

    String[] list = {"50","abc","100","50","Car"};
    double average;
    double sum=0;
    int count =0;
    public static void main(String[] args){
        Program program = new Program();
        try{

            if (program.list == null || program.list.length == 0) {
                throw new NullPointerException("Error: List is null or empty");
            }

        for(int i=0;i<program.list.length;i++) {
            try {
                int num = Integer.parseInt(program.list[i]);
                program.sum += num;
                program.count++;   // counts valids numbers

            } catch (NumberFormatException e) {
                System.out.println(program.list[i] + " is not a number so it is skipped");
            }
        }

            if(program.count == 0){
                throw new ArithmeticException("Error: No valid integers found in the list");
            }
            // calculates average
            program.average = program.sum / program.count; // averages calculates
            System.out.println("The Average is:"+program.average);
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }

    }


}
