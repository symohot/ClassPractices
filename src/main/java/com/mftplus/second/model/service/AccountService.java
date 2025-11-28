package com.mftplus.second.model.service;

import com.mftplus.second.model.entity.Account;
import com.mftplus.second.model.entity.Person;
import com.mftplus.second.model.repository.AccountRepository;

import java.util.UUID;

public class AccountService implements GenericService<Account, UUID> {
    @Override
    public void register(Account account) {
        AccountRepository repo = new AccountRepository();
        repo.save(account);
    }

    @Override
    public void update(UUID uuid) {
        AccountRepository repo = new AccountRepository();
        repo.delete(uuid);
    }

    @Override
    public Account get(UUID uuid) {
        AccountRepository repo = new AccountRepository();
        return repo.get(uuid);
    }
}
