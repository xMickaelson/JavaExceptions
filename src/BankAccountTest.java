public class BankAccountTest {
    public static void main(String[] args){
        BankAccount bankAccount = new BankAccount(10);
        try{
            bankAccount.withDraw(11);
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
