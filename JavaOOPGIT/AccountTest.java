import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    @Test
    public void testThat_whenAccountIsCreated_BalanceisZero(){

        Account myaccount = new Account();

        assertEquals(0, myaccount.getBalance());
    }


    @Test
    public void Test_ThatWhen5kisDeposited_BalanceIs5k(){

        Account account = new Account();
        assertEquals(0, account.getBalance());

        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());

    }

    @Test
    public void TestThatWhen_IWithdraw2k_BalanceIs_3K(){

        Account myaccount = new Account();
        assertEquals(0, myaccount.getBalance());

        myaccount.deposit(5_000);
        assertEquals(5_000, myaccount.getBalance());

        myaccount.withdraw(2_000);
        assertEquals(3_000, myaccount.getBalance());
    }





}
