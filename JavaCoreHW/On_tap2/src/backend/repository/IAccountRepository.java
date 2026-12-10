package backend.repository;

import entity.Account;

import java.util.List;

public interface IAccountRepository {
    List<Account> findAll();
    boolean create(Account account);
    boolean update(int id, String username);
    boolean delete(int id);
    boolean checkUsernameExists(String username, Integer id);
    boolean checkEmailExists(String email, Integer id);
    boolean checkIdExists(int id);
}
