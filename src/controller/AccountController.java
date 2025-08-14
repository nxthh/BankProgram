package controller;

import model.Account;
import model.dto.TransactionRequest;
import model.dto.TransactionResponse;
import model.service.AccountService;
import view.AccountView;

public class AccountController {

    private final AccountView view;
    private final AccountService service;

    public AccountController(AccountView view, AccountService service) {
        this.view = view;
        this.service = service;
    }

    public void createAccount() {
        // Take request
        Account newAccount = view.showAccountCreation();
        // Process
        service.createAccount(newAccount);
    }

    public void findAccountById() {
        Integer id = view.showEnterId();
        view.showAccountDetails(
                service.findById(id)
        );
    }

    public void transferMoney() {
        TransactionRequest request = view.showTransactionRequest();
        service.transferMoney(request);
    }

    public void showTransactionRecords() {
        view.showTransactionRecords(
                service.getAllTransactions()
        );
    }

}
