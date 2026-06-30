package org.example;

import com.codahale.metrics.health.HealthCheck;

public class StudentHealthCheck extends HealthCheck {
    @Override
    protected Result check() throws Exception {
        try {
            DBConnection.getConnection();
            return Result.healthy();
        } catch (Exception e) {
            return Result.unhealthy(
                    "Database connection failed");
        }
    }
    }

