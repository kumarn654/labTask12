import java.util.Scanner;

public class SentenceOperation {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Sentence :");
        String sentences = sc.nextLine();

        String[] words = sentences.split(" ");
        int count = words.length;

        // we are supposing operation si reverse the string which actually complete the requiement of Question
        // Modification of sentences

        try{
            // check sentence is empty or null
            if(sentences == null || sentences.length() == 0) {
                throw new NullPointerException("String is Empty or Null");
            }

                // check words
                if( count <  2){
                    throw new ArrayStoreException("Not Enough sentence");
                }

                // reverse the String

            for(int i=count - 1;i>=0;i--){
                System.out.print(words[i]+" ");
            }


        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }catch (ArrayStoreException e){
            System.out.println(e.getMessage());
        }
    }
}
