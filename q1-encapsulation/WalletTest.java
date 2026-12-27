public class WalletTest {
    public static void main(String[] args) {
     
        // Create two wallets
        MomoWallet wallet1 = new MomoWallet(
            "Ama Mensah", "0241234567", "1234");
        MomoWallet wallet2 = new MomoWallet(
            "Kofi Ansah", "0241234568", "5678");

            System.out.println("======= Wallet 1 Test =======");



    // 1.Valid deposit
    System.out.println("\n1. Valid Deposit Test");
    System.out.println(wallet1.deposit(8000.0) );
    

    //2. Invalid deposit
    System.out.println("\n2. Invalid Deposit Test");
    System.out.println(wallet1.deposit(-500.0));
    
    // 3. Withdrawal with wrong PIN
    System.out.println("\n3. Withdrawal with Wrong PIN ");
    System.out.println(wallet1.withdraw(500.0, "9999"));
    
    // 4. Successful Withdrawal
    System.out.println("\n4. Successful Withdrawal");
    System.out.println(wallet1.withdraw(1000.0, "1234"));
    
    
    
    
    // Add enough money to test daily limit
    wallet1.deposit(600000.0);



    // 5. Withdrawal over daily limit
    System.out.println("\n5. Withdrawal over Daily Limit ");
    System.out.println(wallet1.withdraw(500000.0, "1234") );
    
   
    // 6. Change PIN
    System.out.println("\n6. Change PIN");
    System.out.println(wallet1.changePin("1234", "5678"));

    //Test new PIN
    System.out.println(" Withdrawal using New PIN");
    System.out.println(wallet1.withdraw(500.0, "5678"));

    //9. Invalid phone mumber
    System.out.println("\n9. Invalid Phone Number Test");
    

    try{
        MomoWallet invalidWallet = new MomoWallet("Invalid User", "1234567890", "12");
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }

    //Display Final Wallet Information
    System.out.println("\n======= Final Wallet Information =======");
    System.out.println(wallet1);
    System.out.println(wallet2);
}
}