package org.sample;

import org.openjdk.jmh.annotations.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


//  Настройки можно использовать на уровне класса, они будут применены ко всем тестам в классе
@Fork(1)
@Warmup(iterations = 5)
@Measurement(iterations = 2)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
public class ClassLevelAnnotations {
    @Benchmark
    @BenchmarkMode(Mode.SingleShotTime)
    public String testSingleShotTime() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "A");

        return map.get(1);
    }

    @Benchmark
    @BenchmarkMode(Mode.SampleTime)
    public String testSampleTime() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "A");

        return map.get(1);
    }

    @Benchmark
    @BenchmarkMode(Mode.AverageTime)
    public String testAverageTime() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "A");

        return map.get(1);
    }
}
