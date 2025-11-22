package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.enitity.Account;

public interface AccountRepository extends JpaRepository<Account, Integer>{
}
