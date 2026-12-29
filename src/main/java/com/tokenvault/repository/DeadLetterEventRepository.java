package com.tokenvault.repository;

import com.tokenvault.domain.DeadLetterEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeadLetterEventRepository extends JpaRepository<DeadLetterEvent, String> {
}