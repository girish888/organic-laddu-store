package com.laddu.store.repository;

import com.laddu.store.model.LadduOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LadduOrderRepository extends JpaRepository<LadduOrder, Long> {
}
