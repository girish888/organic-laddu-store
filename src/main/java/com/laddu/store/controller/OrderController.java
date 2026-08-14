package com.laddu.store.controller;

import com.laddu.store.model.LadduOrder;
import com.laddu.store.repository.LadduOrderRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {
    private final LadduOrderRepository ladduOrderRepository;

    public OrderController(LadduOrderRepository ladduOrderRepository) {
        this.ladduOrderRepository = ladduOrderRepository;
    }

    @GetMapping
    public List<LadduOrder> allOrders() {
        return ladduOrderRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LadduOrder createOrder(@Valid @RequestBody LadduOrder order) {
        return ladduOrderRepository.save(order);
    }
}
