package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mmcoe.pojo.Accounts;
import com.mmcoe.pojo.BalanceException;

public class TestAccounts {
    private static Accounts a;
    
    @BeforeAll
    public static void init() {
        a = new Accounts(0);
    }
    
    @Test
    public void testDeposit() {
        assertEquals(10, a.deposit(10));
    }
    
    @Test
    public void testWithdraw() throws BalanceException {
        a.deposit(50);
        assertEquals(30, a.withdraw(20));
    }
    
    @Test
    public void testWithdrawInsufficientBalance() {
        assertThrows(BalanceException.class, () -> a.withdraw(100));
    }
    
    @Test
    public void testNegativeDeposit() {
        assertThrows(IllegalArgumentException.class, () -> a.deposit(-5));
    }
}
