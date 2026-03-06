//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static int divide(int a, int b){
        try{
            return a/b;
        }catch(ArithmeticException | NullPointerException e){
            System.out.println("Arithmetic Expression");
            return -1;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return -1;
        }
    }

    public static void main(String[] args) {
        int[] numerator = {10, 200, 30, 40};
        int[] denominator = {1, 2, 0, 4};

        for(int i = 0; i < 10; i++){
            try{
                System.out.println(divide(numerator[i], denominator[i]));
            }catch(Exception e){
                System.out.println(e);
            }
        }
    }
}