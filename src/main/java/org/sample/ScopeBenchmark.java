package org.sample;

import org.openjdk.jmh.annotations.*;

import java.util.HashMap;
import java.util.Map;

public class ScopeBenchmark {
//    JMH предоставляет нам функциональность для определения области видимости объекта
//    состояния. Мы можем указать эту конфигурацию двумя способами: используя вложенные
//    классы или помечая эталонный класс соответствующей аннотацией.

//    Benchmark. Эти объекты определены для всех потоков бенчмарка
    @State(Scope.Benchmark)
    public static class StateScope {
        public Map<Integer, String> map = new HashMap<>();
    }

    @Benchmark
    @BenchmarkMode(Mode.All)
    @Threads(2)
    public String testBenchmarkScope1(StateScope scope) {
        scope.map.put(1, "A");
        return scope.map.get(1);
    }

    @Benchmark
    @BenchmarkMode(Mode.SampleTime)
    @Threads(4)
    public String testBenchmarkScope2(StateScope scope) {
        scope.map.put(1, "A");
        return scope.map.get(1);
    }
}
