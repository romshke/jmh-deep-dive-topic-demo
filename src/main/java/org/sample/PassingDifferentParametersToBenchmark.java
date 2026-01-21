package org.sample;

import org.openjdk.jmh.annotations.*;

import java.util.HashMap;
import java.util.Map;

@State(Scope.Benchmark)
public class PassingDifferentParametersToBenchmark {

//    Аннотация @Param внедряет указанное значение перед вызовом методов теста производительности
//    Эту аннотацию необходимо использовать внутри класса @State

//    Приведённый пример запустит три теста производительности с заданными значениями.
//    Обратите внимание, что параметрами могут быть примитивные типы данных и их
//    классы-обертки: строка или перечисление.
    @Param({"A", "B", "C"})
    private String letter;
    Map<Integer, String> map;

    @Setup
    public void doSetup() {
        map = new HashMap<>();
        map.put(1, letter);
    }

    @Benchmark
    @BenchmarkMode(Mode.SingleShotTime)
    @Fork(1)
    @Warmup(iterations = 2)
    @Measurement(iterations = 2)
    public String testMethod() {
        System.out.println(map);

        return map.get(1);
    }
}
