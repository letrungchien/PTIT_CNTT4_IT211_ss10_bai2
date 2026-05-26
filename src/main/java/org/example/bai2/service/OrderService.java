package org.example.bai2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai2.dto.CreateOrderRequest;
import org.example.bai2.entity.Order;
import org.example.bai2.entity.User;
import org.example.bai2.repository.OrderRepository;
import org.example.bai2.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("User không tồn tại"));

        Order order = new Order();

        order.setUser(user);
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus("PENDING");

        Order saved = orderRepository.save(order);

        log.info(
                "Tạo đơn hàng thành công orderId={}, userId={}",
                saved.getId(),
                user.getId()
        );

        return saved;
    }
}