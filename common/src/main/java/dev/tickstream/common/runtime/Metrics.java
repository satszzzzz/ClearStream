package dev.tickstream.common.runtime;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.Supplier;

public final class Metrics {
    private final Map<String, LongAdder> counters = new ConcurrentSkipListMap<>();
    private final Map<String, Supplier<Number>> gauges = new ConcurrentSkipListMap<>();
    private final Map<String, LatencyStat> latencies = new ConcurrentSkipListMap<>();

    public LongAdder counter(String name) {
        return counters.computeIfAbsent(name, n -> new LongAdder());
    }

    public void gauge(String name, Supplier<Number> value) {
        gauges.put(name, value);
    }

    public LatencyStat latency(String name) {
        return latencies.computeIfAbsent(name, n -> new LatencyStat());
    }

    String render() {
        StringBuilder out = new StringBuilder(4096);
        counters.forEach((name, c) -> out.append("# TYPE ").append(name).append(" counter\n")
                .append(name).append(' ').append(c.sum()).append('\n'));
        gauges.forEach((name, g) -> out.append("# TYPE ").append(name).append(" gauge\n")
                .append(name).append(' ').append(g.get()).append('\n'));
        latencies.forEach((name, l) -> l.render(out, name));
        return out.toString();
    }
}