package dev.tickstream.common.runtime;

import java.util.concurrent.atomic.LongAdder;

public final class LatencyStat {
    private static final long[] BOUNDS_NANOS = {
            1_000, 2_000, 5_000, 10_000, 25_000, 50_000, 100_000, 250_000, 500_000,
            1_000_000, 2_500_000, 5_000_000, 10_000_000, 25_000_000, 50_000_000, 100_000_000,
            250_000_000, 500_000_000, 1_000_000_000
    };

    private final LongAdder[] buckets = new LongAdder[BOUNDS_NANOS.length + 1];
    private final LongAdder sumNanos = new LongAdder();

    LatencyStat() {
        for(int i=0; i < buckets.length; i+=1)
        {
            buckets[i] = new LongAdder();
        }
    }

    public void recordNanos(long nanos) {
        long value = Math.max(0, nanos);
        int i=0;
        while( i < BOUNDS_NANOS.length && value > BOUNDS_NANOS[i]) {
            i+=1;
        }

        buckets[i].increment();
        sumNanos.add(value);
    }

    void render(StringBuilder out, String name) {
        out.append("# TYPE ").append(name).append(" histogram\n");
        long cumulative =0;
        for (int i = 0; i < BOUNDS_NANOS.length; i++) {
            cumulative += buckets[i].sum();
            out.append(name).append("_bucket{le=\"").append(BOUNDS_NANOS[i] / 1e9).append("\"} ")
                    .append(cumulative).append('\n');
        }
        cumulative += buckets[BOUNDS_NANOS.length].sum();
        out.append(name).append("_bucket{le=\"+Inf\"} ").append(cumulative).append('\n');
        out.append(name).append("_sum ").append(sumNanos.sum() / 1e9).append('\n');
        out.append(name).append("_count ").append(cumulative).append('\n');
    }
}
