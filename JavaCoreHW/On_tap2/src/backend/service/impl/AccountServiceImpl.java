package backend.service.impl;

import backend.repository.IAccountRepository;
import backend.repository.impl.AccountRepositoryImpl;
import backend.service.IAccountService;
import entity.Account;

import java.util.List;

public class AccountServiceImpl implements IAccountService {
    private IAccountRepository repository;
    public AccountServiceImpl(){
        this.repository = new AccountRepositoryImpl();
    }
    @Override
    public List<Account> findAll() {
        return repository.findAll();
    }

    @Override
    public boolean create(Account account) {
        return repository.create(account);
    }

    @Override
    public boolean update(int id, String username) {
        return repository.update(id, username);
    }

    @Override
    public boolean delete(int id) {
        return repository.delete(id);
    }

    @Override
    public boolean checkUsernameExists(String username, Integer id) {
        return repository.checkUsernameExists(username, id);
    }

    @Override
    public boolean checkEmailExists(String email, Integer id) {
        return repository.checkEmailExists(email, id);
    }

    @Override
    public boolean checkIdExists(int id) {
        return repository.checkIdExists(id);
    }
}
