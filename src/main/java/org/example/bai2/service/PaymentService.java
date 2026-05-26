package org.example.bai2.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai2.dto.PaymentRequest;
import org.example.bai2.entity.Order;
import org.example.bai2.entity.User;
import org.example.bai2.entity.UserAccount;
import org.example.bai2.repository.OrderRepository;
import org.example.bai2.repository.UserAccountRepository;
import org.example.bai2.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public String pay(PaymentRequest request) {

        try {

            User user = userRepository.findById(request.getUserId())
                    .orElse(null);

            if (user == null) {
                log.warn("Không tìm thấy userId={}",
                        request.getUserId());
                return "User không tồn tại";
            }

            Order order = orderRepository.findById(
                            request.getOrderId())
                    .orElse(null);

            if (order == null) {
                log.warn("Không tìm thấy orderId={}",
                        request.getOrderId());
                return "Order không tồn tại";
            }

            if (!order.getUser().getId()
                    .equals(user.getId())) {

                log.warn(
                        "User {} cố thanh toán order {} không thuộc quyền sở hữu",
                        user.getId(),
                        order.getId());

                return "Order không thuộc về user";
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order {} đã được thanh toán trước đó",
                        order.getId());

                return "Order đã thanh toán";
            }

            UserAccount account =
                    accountRepository.findByUserId(user.getId())
                            .orElse(null);

            if (account == null) {

                log.warn(
                        "Không tìm thấy tài khoản của userId={}",
                        user.getId());

                return "Tài khoản không tồn tại";
            }

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Tài khoản userId={} không đủ tiền",
                        user.getId());

                return "Số dư không đủ";
            }


            if (request.getAmount().equals(9999D)) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount());

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công orderId={}, userId={}, amount={}",
                    order.getId(),
                    user.getId(),
                    request.getAmount());

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán orderId={}, userId={}",
                    request.getOrderId(),
                    request.getUserId(),
                    e);

            throw e;
        }
    }
}
