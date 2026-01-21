package org.sample;

import org.openjdk.jmh.annotations.*;

import java.util.HashMap;
import java.util.Map;

@State(Scope.Thread)
public class StateObjectInvocationLevel {
    Map<Integer, String> map;

//    Методы, помеченные @Setup выполняются перед запуском бенчмарка
    @Setup()
    public void doSetup() {
        map = new HashMap<>();
        System.out.println("Setup");
    }

    @Benchmark
    public String testMethod() {
        map.put(1, "A");
        return map.get(1);
    }

//    Методы, помеченные @Teardown после методов бенчмаркинга
    @TearDown()
    public void doTearDown() {
        System.out.println("Tear down");
    }

//    Эти аннотации имеют уровни, которые позволяют выбирать, когда их следует вызывать
//    Trial. Методы проверки работоспособности этого уровня выполняются перед всеми
//    бенчмарками в случае использования @Setup и после всех бенчмарков в случае использования
//    @Teardown

//    Iteration. На этом уровне задаются методы проверки, которые будут выполняться до и после
//    каждой итерации бенчмарка, включая итерации прогрева.

//    Invocation. На этом уровне методы фикстуры выполняются до и после каждого вызова метода
//    бенчмарка.

    @Setup(Level.Iteration)
    public void doSetup1() {
        map = new HashMap<>();
        map.put(1, "A");

        System.out.println("Setup");
    }

    @Benchmark
    @BenchmarkMode(Mode.SingleShotTime)
    @Fork(1)
    @Warmup(iterations = 2)
    @Measurement(iterations = 2)
    public String testMethod1() {
        return map.get(1);
    }

    @TearDown(Level.Iteration)
    public void check() {
        map.remove(1);

        System.out.println("Tear down");
    }
}
