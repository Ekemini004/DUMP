import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    @Test
    public void testThat_whenAccountIsCreated_Balance_Is_Zero(){

        Account myaccount = new Account("Bigkems", "1212");

        assertEquals(0, myaccount.getBalance());
    }


    @Test
    public void Test_ThatWhen5kisDeposited_BalanceIs5k(){

        Account myaccount = new Account("Bigkems", "1234");
        assertEquals(0, myaccount.getBalance());

        myaccount.deposit(5_000);
        assertEquals(5_000, myaccount.getBalance());

    }


    @Test
    public void TestThatWhen_IWithdraw2k_BalanceIs_3K(){

        Account myaccount = new Account("ekemini", "1234");
        assertEquals(0, myaccount.getBalance());

        myaccount.deposit(5_000);
        assertEquals(5_000, myaccount.getBalance());

        myaccount.withdraw(2_000, "1212");
        assertEquals(3_000, myaccount.getBalance());
    }











}