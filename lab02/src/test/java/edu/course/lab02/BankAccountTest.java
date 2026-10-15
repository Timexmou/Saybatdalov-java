package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    // Конструктор — создаёт счёт с корректным балансом
    @Test
    void constructor_createsAccount() {
        BankAccount account = new BankAccount(100);
        assertEquals(100, account.getBalance());
    }

    // getBalance
    @Test
    void getBalance_returnsBalance() {
        BankAccount account = new BankAccount(100);
        assertEquals(100, account.getBalance());
    }

    // deposit
    @Test
    void deposit_increasesBalance() {
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        assertEquals(150, account.getBalance());
    }

    // withdraw
    @Test
    void withdraw_reducesBalance() {
        BankAccount account = new BankAccount(100);
        account.withdraw(30);
        assertEquals(70, account.getBalance());
    }

    // Проверка исключения при превышении остатка
    @Test
    void withdraw_throwsWhenAmountExceedsBalance() {
        BankAccount account = new BankAccount(100);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(150));
    }
}