package com.tokenvault.service;

import com.tokenvault.dto.ReserveRequest;
import com.tokenvault.dto.ReserveResponse;

public interface ReservationStrategy {

    ReserveResponse reserve(ReserveRequest request);
}