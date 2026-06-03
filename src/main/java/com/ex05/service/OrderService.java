package com.ex05.service;

import com.ex05.dto.CreateOrderRequest;
import com.ex05.dto.OrderItemRequest;
import com.ex05.entity.Order;
import com.ex05.entity.OrderItem;
import com.ex05.entity.Product;
import com.ex05.entity.User;
import com.ex05.repository.OrderItemRepository;
import com.ex05.repository.OrderRepository;
import com.ex05.repository.ProductRepository;
import com.ex05.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Order createOrder(CreateOrderRequest request, Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        BigDecimal totalMoney = BigDecimal.ZERO;

        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();

        Order savedOrder = orderRepository.save(order);

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm id: " + itemRequest.getProductId()));

            BigDecimal priceBuy = product.getPrice();
            BigDecimal itemTotal = priceBuy.multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            totalMoney = totalMoney.add(itemTotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceBuy(priceBuy)
                    .build();

            orderItemRepository.save(orderItem);
        }

        savedOrder.setTotalMoney(totalMoney);
        return orderRepository.save(savedOrder);
    }

    public List<Order> getMyOrders(Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        return orderRepository.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng id: " + id));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
