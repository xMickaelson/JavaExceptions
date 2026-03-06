public class Finally {
    public static int divide(int a, int b){
        try{
            return (a/b);
        }catch(Exception e){
            return -1;
        }finally {
            System.out.println("Execution completed");
        }
    }

    public static void main(String[] args){
        System.out.println(divide(1, 0));
    }
}
