package com.tokenvault.service;

import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;
import jakarta.persistence.OptimisticLockException;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@Profile("optimistic")
public class OptimisticReservationStrategy implements ReservationStrategy {

    private final OptimisticReservationExecutor executor;

    public OptimisticReservationStrategy(OptimisticReservationExecutor executor) {
        this.executor = executor;
    }

    @Override
    @Retryable(
            retryFor = {
                    ObjectOptimisticLockingFailureException.class,
                    OptimisticLockingFailureException.class,
                    OptimisticLockException.class
            },
            maxAttempts = 3,
            backoff = @Backoff(delay = 15, maxDelay = 60, multiplier = 2, random = true)
    )
    public ReserveResponse reserve(ReserveRequest request) {
        return executor.executeReserve(request);
    }
}