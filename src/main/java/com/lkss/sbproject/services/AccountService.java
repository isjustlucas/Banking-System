package com.lkss.sbproject.services;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lkss.sbproject.dto.UserUpdateRequest;
import com.lkss.sbproject.entities.Account;
import com.lkss.sbproject.exceptions.AccountNotFoundException;
import com.lkss.sbproject.exceptions.CannotDeleteAccountException;
import com.lkss.sbproject.repositories.AccountRepository;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    private void validateHolder(String holder) {
        if (holder == null || holder.isBlank()) {
            throw new IllegalArgumentException("Holder's name is obligatory");
        }
    }

    public Account createAccount(String holder) {
        validateHolder(holder);
        return repository.save(new Account(holder));
    }

    public Account findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }

    @Transactional
    public Account deposit(Long id, BigDecimal amount) {
        Account account = findById(id);
        account.deposit(amount);
        return repository.save(account);
    }

    @Transactional
    public Account withdraw(Long id, BigDecimal amount) {
        Account account = findById(id);
        account.withdraw(amount);
        return repository.save(account);
    }

    @Transactional
    public void removeById(Long id) {
        Account account = findById(id);
        if (account.getBalance().compareTo(BigDecimal.ZERO) > 0) {
            throw new CannotDeleteAccountException(id, account.getBalance());
        }
        repository.delete(account);
    }

    @Transactional
    public Account update(Long id, UserUpdateRequest dto) {
        validateHolder(dto.holder());
        
        Account account = findById(id);
        account.updateHolder(dto.holder());
        return repository.save(account);
    }
}
