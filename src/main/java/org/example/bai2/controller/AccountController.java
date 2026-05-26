package org.example.bai2.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai2.dto.CreateAccountRequest;
import org.example.bai2.entity.UserAccount;
import org.example.bai2.service.AccountService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount createAccount(
            @RequestBody CreateAccountRequest request) {

        return accountService.createAccount(request);
    }
}
