package com.kce.wallet.service;

import com.kce.wallet.exception.*;
import com.kce.wallet.model.*;
import com.kce.wallet.util.IdGenerator;

import java.util.*;

public class WalletService {
    private Map<String, Wallet> wallets = new HashMap<>();
    private Map<String, List<StatementEntry>> statements = new HashMap<>();

    public Wallet createWallet(User user) {
        String walletId = IdGenerator.generateId("WAL");
        Wallet wallet = new Wallet(walletId, user);
        wallets.put(walletId, wallet);
        statements.put(walletId, new ArrayList<>());
        return wallet;
    }

    public void topUp(Wallet wallet, double amount) {
        wallet.credit(amount);
        addStatement(wallet, "TopUp", amount);
    }

    public void transfer(Wallet from, Wallet to, double amount) throws InsufficientBalanceException {
        if (from.getBalance() < amount) {
            throw new InsufficientBalanceException("Not enough balance for transfer!");
        }
        from.debit(amount);
        to.credit(amount);
        addStatement(from, "Transfer Out", -amount);
        addStatement(to, "Transfer In", amount);
    }

    public void payMerchant(Wallet wallet, double amount) throws InsufficientBalanceException {
        if (wallet.getBalance() < amount) {
            throw new InsufficientBalanceException("Not enough balance to pay!");
        }
        wallet.debit(amount);
        addStatement(wallet, "Payment", -amount);
    }

    public void refund(Wallet wallet, double amount) {
        wallet.credit(amount);
        addStatement(wallet, "Refund", amount);
    }

    public List<StatementEntry> getStatement(Wallet wallet) {
        return statements.get(wallet.getWalletId());
    }

    private void addStatement(Wallet wallet, String type, double amount) {
        StatementEntry entry = new StatementEntry(
                IdGenerator.generateId("TXN"), type, amount, wallet.getBalance());
        statements.get(wallet.getWalletId()).add(entry);
    }
}
