package org.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;

import java.util.HashMap;
import java.util.Map;

@State(Scope.Thread)
public class ClassLevelScope {
    public Map<Integer, String> map = new HashMap<>();

    @Benchmark
    @Threads(4)
    public String testMultipleThreads() {
        map.put(1, "A");

        return map.get(1);
    }
}
