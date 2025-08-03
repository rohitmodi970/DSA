public class OPPS2 {
    public static void main(String[] args) {
        BankAccount myAcc = new BankAccount();
        myAcc.username = "rohitModi";
//        myAcc.password = "1234";//the field password is not visible boz it private
        myAcc.setPassword("rkm@123");
    }
}
class BankAccount{
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    }

}