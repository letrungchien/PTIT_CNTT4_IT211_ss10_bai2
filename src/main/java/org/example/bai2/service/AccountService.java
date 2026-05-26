package org.example.bai2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai2.dto.CreateAccountRequest;
import org.example.bai2.entity.User;
import org.example.bai2.entity.UserAccount;
import org.example.bai2.repository.UserAccountRepository;
import org.example.bai2.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User không tồn tại"));

        UserAccount account = new UserAccount();
        account.setUser(user);
        account.setBalance(request.getBalance());

        UserAccount saved = accountRepository.save(account);

        log.info("Khởi tạo tài khoản thành công cho userId={}",
                user.getId());

        return saved;
    }
}
