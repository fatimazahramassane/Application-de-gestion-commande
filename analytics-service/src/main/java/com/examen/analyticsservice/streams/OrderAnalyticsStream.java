package com.examen.analyticsservice.streams;

import com.examen.analyticsservice.dto.OrderEvent;
import com.examen.analyticsservice.dto.OrderStats;
import org.apache.kafka.common.serialization.Serde;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.*;
import org.apache.kafka.streams.state.WindowStore;
import org.apache.kafka.common.utils.Bytes;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JsonSerde;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Configuration
public class OrderAnalyticsStream {

    public static final String INPUT_TOPIC = "orders";
    public static final String OUTPUT_TOPIC = "order-analytics";

    private final Map<String, OrderStats> latestStats = new ConcurrentHashMap<>();

    @Bean
    public KStream<String, OrderEvent> processOrders(StreamsBuilder streamsBuilder) {

        Serde<OrderEvent> orderEventSerde = new JsonSerde<>(OrderEvent.class);
        Serde<OrderStats> orderStatsSerde = new JsonSerde<>(OrderStats.class);

        KStream<String, OrderEvent> ordersStream = streamsBuilder
                .stream(INPUT_TOPIC, Consumed.with(Serdes.String(), orderEventSerde));

        ordersStream
                .groupByKey()
                .windowedBy(TimeWindows.of(Duration.ofSeconds(5)))
                .aggregate(
                        () -> new OrderStats(),
                        (key, orderEvent, stats) -> {
                            stats.setOrderCount(stats.getOrderCount() + 1);
                            stats.setTotalAmount(stats.getTotalAmount() + orderEvent.getTotalAmount());
                            return stats;
                        },
                        Materialized.<String, OrderStats, WindowStore<Bytes, byte[]>>as("order-stats-store")
                                .withKeySerde(Serdes.String())
                                .withValueSerde(orderStatsSerde)
                )
                .toStream()
                .map((windowedKey, stats) -> {
                    String windowStart = Instant.ofEpochMilli(windowedKey.window().start())
                            .atZone(ZoneId.systemDefault())
                            .format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                    String windowEnd = Instant.ofEpochMilli(windowedKey.window().end())
                            .atZone(ZoneId.systemDefault())
                            .format(DateTimeFormatter.ofPattern("HH:mm:ss"));

                    stats.setWindowStart(windowStart);
                    stats.setWindowEnd(windowEnd);

                    latestStats.put(windowStart + "-" + windowEnd, stats);

                    return new KeyValue<>(windowedKey.key(), stats);
                })
                .to(OUTPUT_TOPIC, Produced.with(Serdes.String(), orderStatsSerde));

        return ordersStream;
    }

    public Map<String, OrderStats> getLatestStats() {
        return latestStats;
    }
}