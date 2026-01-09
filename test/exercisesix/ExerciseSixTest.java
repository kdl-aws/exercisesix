package exercisesix;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExerciseSixTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();   
    SavingsAccount andreiAcc;
    SavingsAccount joshuaAcc;
    BankAccountManager magicBank;
    
    @BeforeEach
    void setup() {
        this.andreiAcc = new SavingsAccount("Andrei Raphel Amang");
        this.joshuaAcc = new SavingsAccount("Joshua Caranzo");
        this.magicBank = new BankAccountManager();
        magicBank.addAccount(andreiAcc);
        
        outContent.reset();
        System.setOut(new PrintStream(outContent));
    }
    
    @DisplayName("Create savings account")
    @Test
    void testSavingsAccount_CreateSavingsAccount_CorrectAccountName() {
        assertEquals("Andrei Raphel Amang", andreiAcc.getOwnerName(), () -> "Name does not match");
    }
    

    @DisplayName("Get owner name")
    @Test
    void testDeposit_GetUserName_CorrectUserName() {
        assertEquals("Andrei Raphel Amang", andreiAcc.getOwnerName(), () -> "Name does not match");
    }
    
    @DisplayName("Deposit a positive amount")
    @Test
    void testDeposit_DepositPositiveAmount_SuccessfulDeposit() {
        try {
            andreiAcc.deposit(420);
        } catch (Exception e) {
            assertFalse(false);
        }
        
        String output = outContent.toString(); 
        assertTrue(output.contains("Deposited: Php 420"));
        andreiAcc.printBalance();
        output = outContent.toString(); 
        assertTrue(output.contains("Current Balance: Php 420"));
    }
    
    @DisplayName("Deposit nothing")
    @Test
    void testDeposit_DepositZero_FailedDeposit() {
        assertThrows(InvalidAmountException.class, () -> andreiAcc.deposit(0));
        
        Exception exception = assertThrows(InvalidAmountException.class, () -> {
            andreiAcc.deposit(0);
        });
        assertEquals("The deposit amount must be greater than zero!", exception.getMessage());
    }
    
    @DisplayName("Deposit negative")
    @Test
    void testDeposit_DepositNegative_FailedDeposit() {
        assertThrows(InvalidAmountException.class, () -> andreiAcc.deposit(-100));
        
        Exception exception = assertThrows(InvalidAmountException.class, () -> {
            andreiAcc.deposit(-100);
        });
        assertEquals("The deposit amount must be greater than zero!", exception.getMessage());
    }
    
    @DisplayName("Deposit when account is frozen")
    @Test
    void testDeposit_DepositWhenAccountIsFrozen_FailedDeposit() {
        andreiAcc.freezeAccount();
        assertThrows(AccountFrozenException.class, () -> andreiAcc.deposit(10000));
    }
    
    @DisplayName("Withdraw a positive amount")
    @Test
    void testWithdraw_WithdrawPositiveAmount_SuccessfulWithdrawal() {
        try {
            andreiAcc.deposit(690);
        } catch (Exception e) {
            assertFalse(false);
        }
        try {
            andreiAcc.withdraw(420);
        } catch (Exception e) {
            assertFalse(false);
        }
        
        String output = outContent.toString(); 
        assertTrue(output.contains("Withdrawn: Php 420"));
        andreiAcc.printBalance();
        output = outContent.toString(); 
        assertTrue(output.contains("Current Balance: Php 270"));
    }
    
    @DisplayName("Withdraw nothing")
    @Test
    void testWithdraw_WithdrawZero_FailedWithdrawal() {
        try {
            andreiAcc.deposit(690);
        } catch (Exception e) {
            assertFalse(false);
        }
        Exception exception = assertThrows(InvalidAmountException.class, () -> {
            andreiAcc.withdraw(0);
        });
        assertEquals("The withdrawn amount must be greater than zero!", exception.getMessage());
    }
    
    @DisplayName("Withdraw a negative amount")
    @Test
    void testWithdraw_WithdrawNegative_FailedWithdrawal() {
        try {
            andreiAcc.deposit(690);
        } catch (Exception e) {
            assertFalse(false);
        }
        Exception exception = assertThrows(InvalidAmountException.class, () -> {
            andreiAcc.withdraw(-40);
        });
        assertEquals("The withdrawn amount must be greater than zero!", exception.getMessage());
    }
    
    @DisplayName("Withdraw insufficient balance")
    @Test
    void testDeposit_WithdrawInsufficientBalance_FailedWithdrawal() {
        try {
            andreiAcc.deposit(690);
        } catch (Exception e) {
            assertFalse(false);
        }
        Exception exception = assertThrows(InsufficientFundsException.class, () -> {
            andreiAcc.withdraw(1000);
        });
        assertEquals("Insufficient balance! Cannot withdraw!", exception.getMessage());
    }
    
    @DisplayName("Deposit when account is frozen")
    @Test
    void testFreezeAccountAndWithdraw_FreezeAccountAndWithdraw_FrozenAccountCannotWithdraw() {
        try {
            andreiAcc.deposit(690);
        } catch (Exception e) {
            assertFalse(false);
        }
        andreiAcc.freezeAccount();
        assertThrows(AccountFrozenException.class, () -> andreiAcc.withdraw(10000));
    }
    
    @DisplayName("Add an account to bank account manager")
    @Test
    void testAddAccount_AddSavingsAccount_AddingSuccessful() {
        magicBank.addAccount(joshuaAcc);
        magicBank.listAccounts();
        String output = outContent.toString(); 
        assertTrue(output.contains("Account name: Joshua Caranzo\t\t\tBalance: Php 0.0"));
    }
    
    @DisplayName("Get invalid account in bank account manager")
    @Test
    void testGetAccount_GetAccountNumberTen_ThrowNullPointerException() {
        assertThrows(NullPointerException.class, () -> magicBank.getAccount(10));
    }
    
    @DisplayName("Filter transaction history (positive filter)")
    @Test
    void testFilterTransactionsAbove_DepositWithdrawThenFilter_FilteredCorrectly() {
        try {
            andreiAcc.deposit(690);
            andreiAcc.withdraw(100);
            andreiAcc.deposit(500);
            andreiAcc.withdraw(700);
        } catch (Exception e) {
            assertFalse(false);
        }

        List<Transaction> transHist = andreiAcc.getTransactionHistory();
        List<Transaction> filteredHist1 = new ArrayList<>();
        
        try {
            filteredHist1 = magicBank.filterTransactionsAbove(500, transHist);
        } catch (Exception e) {
            assertFalse(false);
        }
        

        magicBank.printTransactions(filteredHist1);
        
        String output = outContent.toString(); 
        System.out.println();
        assertTrue(output.contains("Transaction: deposit\t\t\t Amount: Php 690.0"
                + "\r\nTransaction: deposit\t\t\t Amount: Php 500.0"
                + "\r\nTransaction: withdraw\t\t\t Amount: Php 700.0"));
    }
    
    @DisplayName("Filter transaction history (negative filter)")
    @Test
    void testFilterTransactionsAbove_NegativeFilter_FilteringFail() {
        try {
            andreiAcc.deposit(690);
            andreiAcc.withdraw(100);
        } catch (Exception e) {
            assertFalse(false);
        }

        List<Transaction> transHist = andreiAcc.getTransactionHistory();

        assertThrows(InvalidAmountException.class, () -> magicBank.filterTransactionsAbove(-50, transHist));
    }
    
    @DisplayName("Sort transaction history (positive filter)")
    @Test
    void testSortTransactionsByAmount_DepositWithdrawThenSort_CorrectlySorted() {
        try {
            andreiAcc.deposit(690);
            andreiAcc.withdraw(100);
            andreiAcc.deposit(500);
            andreiAcc.withdraw(700);
        } catch (Exception e) {
            assertFalse(false);
        }

        List<Transaction> transHist = andreiAcc.getTransactionHistory();
        List<Transaction> sortedHist = new ArrayList<>();
        
        try {
            sortedHist = magicBank.sortTransactionsByAmount(transHist);
        } catch (Exception e) {
            assertFalse(false);
        }

        magicBank.printTransactions(sortedHist);
        
        String output = outContent.toString(); 
        System.out.println();
        assertTrue(output.contains("Transaction: withdraw\t\t\t Amount: Php 100.0"
                + "\r\nTransaction: deposit\t\t\t Amount: Php 500.0"
                + "\r\nTransaction: deposit\t\t\t Amount: Php 690.0"
                + "\r\nTransaction: withdraw\t\t\t Amount: Php 700.0"));
    }
    
    @DisplayName("Check if successfully frozen account")
    @Test
    void testIsFrozen_FreezeAndCheck_FrozenIsTrue() {
        andreiAcc.freezeAccount();
        assertEquals(andreiAcc.isFrozen(), true);
    }
    
    @DisplayName("Check if successfully thawed account")
    @Test
    void testIsFrozen_FreezeThawThenCheck_FrozenIsFalse() {
        andreiAcc.freezeAccount();
        andreiAcc.unfreezeAccount();
        assertEquals(andreiAcc.isFrozen(), false);
    }
    
    @DisplayName("Check print balance")
    @Test
    void testPrintBalance_DepositAndPrint_PrintedCorrectly() {
        try {
            andreiAcc.deposit(420);
        } catch (Exception e) {
            assertFalse(false);
        }
        
        double balance = andreiAcc.getBalance();

        String output = outContent.toString(); 
        assertEquals(balance, 420);
    }
}
