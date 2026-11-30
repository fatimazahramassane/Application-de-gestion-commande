package com.examen.analyticsservice.web;

import com.examen.analyticsservice.dto.OrderStats;
import com.examen.analyticsservice.streams.OrderAnalyticsStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final OrderAnalyticsStream analyticsStream;

    public AnalyticsController(OrderAnalyticsStream analyticsStream) {
        this.analyticsStream = analyticsStream;
    }

    @GetMapping("/stats")
    public Collection<OrderStats> getLatestStats() {
        return analyticsStream.getLatestStats().values();
    }
}