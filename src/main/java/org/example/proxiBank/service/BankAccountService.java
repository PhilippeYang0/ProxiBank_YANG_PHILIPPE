package org.example.proxiBank.service;

import lombok.AllArgsConstructor;
import org.example.proxiBank.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BankAccountService {
    final BankAccountRepository bankAccountRepository;


}
