package com.tyss.ibm.apicreation_github_cicd.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class WalletService {

    private UserService userService;

    @Transactional
    public void transfer(Long senderId, Long receiverId, Double amount) {

        userService.debit(senderId, amount);
        userService.credit(receiverId, amount);
    }
}
