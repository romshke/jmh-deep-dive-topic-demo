package org.sample;

import org.openjdk.jmh.annotations.*;

import java.util.HashMap;
import java.util.Map;

public class ScopeGroup {
//    JMH предоставляет нам функциональность для определения области видимости объекта
//    состояния. Мы можем указать эту конфигурацию двумя способами: используя вложенные
//    классы или помечая эталонный класс соответствующей аннотацией.

    @State(Scope.Group)
    public static class StateScope {
        public Map<Integer, String> map = new HashMap<>();
    }

//    Группы A и B имеют собственные экземпляры HashMap
    @Benchmark
    @BenchmarkMode(Mode.SampleTime)
    @Group("A")
    public String testGroupA(StateScope scope) {
        scope.map.put(1, "A");
        return scope.map.get(1);
    }

    @Benchmark
    @BenchmarkMode(Mode.SingleShotTime)
    @Group("B")
    public String testGroupB(StateScope scope) {
        scope.map.put(1, "A");
        return scope.map.get(1);
    }
}
