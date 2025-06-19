package Service;

import DAO.AccountDAO;
import Model.Account;

public class AccountService {
    //constructors
    public AccountDAO accountDAO;

    public AccountService(){
        accountDAO = new AccountDAO();
    }

    public AccountService(AccountDAO accountDAO){
        this.accountDAO = accountDAO;
    }
    
    //methods
    public Account register(Account account) {
        if (accountDAO.getAccountByUsername(account.getUsername()) != null) return null;
        else if (account.getUsername().isBlank()) return null;
        else if (account.getPassword().length() < 4) return null;
        return accountDAO.insertAccount(account);
    }

    public Account login(String username, String password) {
        return accountDAO.getAccountByUsernameAndPassword(username, password);
    }
}
