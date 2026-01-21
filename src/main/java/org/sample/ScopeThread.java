package org.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;

import java.util.HashMap;
import java.util.Map;

public class ScopeThread {
//    JMH предоставляет нам функциональность для определения области видимости объекта
//    состояния. Мы можем указать эту конфигурацию двумя способами: используя вложенные
//    классы или помечая эталонный класс соответствующей аннотацией.

//    Thread. Объекты классов, помеченных этой областью видимости состояния, будут
//    принадлежать одному потоку. Для каждого потока JMH создает отдельный экземпляр.
    @State(Scope.Thread)
    public static class StateScope {
        public Map<Integer, String> map = new HashMap<>();
    }

//    В этом примере у вас будет четыре разных объекта HashMap для каждого потока.
//    Класс состояния должен быть public и static
    @Benchmark
    @Threads(4)
    public String testMultipleThreads(StateScope scope) {
        scope.map.put(1, "A");
        return scope.map.get(1);
    }
}
