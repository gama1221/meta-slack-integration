package com.cbe.smps.common.test;

import org.springframework.stereotype.Service;
import java.time.Year;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RegistrationNumberGenerator {

    private final AtomicLong counter = new AtomicLong(1);

    public String generate() {
        String year = String.valueOf(Year.now().getValue());
        long sequence = counter.getAndIncrement();

        // Format: REG-2025-00001
        return String.format("REG-%s-%05d", year, sequence);
    }
}