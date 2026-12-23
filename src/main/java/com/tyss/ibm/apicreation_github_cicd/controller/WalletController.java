package com.tyss.ibm.apicreation_github_cicd.controller;


import com.tyss.ibm.apicreation_github_cicd.entity.User;
import com.tyss.ibm.apicreation_github_cicd.service.UserService;
import com.tyss.ibm.apicreation_github_cicd.service.WalletService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wallet")
@AllArgsConstructor
public class WalletController {

    private WalletService walletService;
    private UserService userService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long senderId, @RequestParam Long receiverId, @RequestParam Double amount) {
        // Implement the transfer logic here
        try{
            walletService.transfer(senderId, receiverId, amount);
        } catch (Exception e) {
            return "Transfer failed: " + e.getMessage();
        }
        return "Transfer successful";
    }


    @GetMapping("/{userId}")
    public User getWalletById(@PathVariable Long userId) {
        return userService.getWalletById(userId);
    }

    @GetMapping("/all")
    public List<User> getAllWallets() {
        return userService.getAllWallets();
    }


    @GetMapping("/balance/{userId}")
    public Double getBalance(@PathVariable Long userId) {
        return userService.getBalance(userId);
    }

    @GetMapping("/username/{username}")
    public User getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }

}
